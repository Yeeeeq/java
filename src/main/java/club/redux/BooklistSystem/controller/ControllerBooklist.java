package club.redux.BooklistSystem.controller;


import club.redux.BooklistSystem.entity.*;
import club.redux.BooklistSystem.service.*;
import club.redux.BooklistSystem.util.ImageManager;
import club.redux.BooklistSystem.util.TableCell;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.*;

@Controller
@RequestMapping("/booklist")
public class ControllerBooklist {

    private final ServiceBooklist serviceBooklist;

    private final ServiceBook serviceBook;

    private final ServiceUser serviceUser;

    private final ServiceComment serviceComment;

    private final ServiceBooklistBook serviceBooklistBook;

    private final ServiceLiked serviceLiked;


    private final int PAGE_SIZE = 12;

    @Autowired
    public ControllerBooklist(ServiceBooklist serviceBooklist, ServiceBook serviceBlog, ServiceUser serviceUser, ServiceComment serviceComment, ServiceBooklistBook serviceBooklistBook, ServiceLiked serviceLikes) {
        this.serviceBooklist = serviceBooklist;
        this.serviceBook = serviceBlog;
        this.serviceUser = serviceUser;
        this.serviceComment = serviceComment;
        this.serviceBooklistBook = serviceBooklistBook;
        this.serviceLiked = serviceLikes;
    }

    @GetMapping("/rank")
    public String booklistRank(Pageable pageable, Model model) {
        Page<EntityBooklist> booklistPage = serviceBooklist.findAllByLikes(PageRequest.of(pageable.getPageNumber(), PAGE_SIZE));
        List<EntityBooklist> booklists = booklistPage.getContent();
        List<List<TableCell>> rows = new ArrayList<>();

        int rank = 1;
        for (EntityBooklist booklist : booklists) {
            List<TableCell> row = List.of(
                    new TableCell(String.valueOf(rank++)),
                    new TableCell(booklist.getName(), "/booklist/" + booklist.getId(), "GET"),
                    new TableCell(booklist.getUser().getUsername()),
                    new TableCell(String.valueOf(booklist.getLikes().size()))
            );
            rows.add(row);
        }

        int pre = booklistPage.previousOrFirstPageable().getPageNumber();
        int next = booklistPage.nextOrLastPageable().getPageNumber();

        model.addAttribute("current", pageable.getPageNumber() + 1);
        model.addAttribute("pre", pre);
        model.addAttribute("next", next);
        model.addAttribute("total", booklistPage.getTotalPages());

        model.addAttribute("headers", new String[]{"排名", "书单名", "创建者", "点赞数"});
        model.addAttribute("rows", rows);

        return "booklist/rank";
    }

    @GetMapping("/create")
    public String createBooklist(RedirectAttributes redirectAttributes, HttpServletRequest request, Model model) {
        String refererUrl = Optional.ofNullable(request.getHeader("Referer")).orElse("/");
        model.addAttribute("refererUrl", refererUrl);

        return "booklist/create";
    }

    @PostMapping("/doCreate")
    public String doCreateBooklist(HttpServletRequest request, Model model, HttpSession session) {
        String refererUrl = Optional.ofNullable(request.getHeader("Referer")).orElse("/");

        String name = request.getParameter("name");
        String type = request.getParameter("type");
        String introduction = request.getParameter("introduction");
        if (Objects.equals(name, "") || Objects.equals(type, "") || Objects.equals(introduction, "")) {
            return "redirect:" + refererUrl;
        } else {
            EntityUser entityUser = (EntityUser) request.getSession().getAttribute("loginUser");
            EntityBooklist entityBooklist = new EntityBooklist();
            entityBooklist.setUpdateTime(new Date());
            entityBooklist.setName(name);
            entityBooklist.setType(type);
            entityBooklist.setIntroduction(introduction);
            entityBooklist.setUser(entityUser);
            entityBooklist.setCover(
                    Optional.ofNullable(ImageManager.update(request, "cover"))
                            .filter(p -> !p.isEmpty())
                            .orElse(ImageManager.DEFAULT_IMAGE)
            );
            serviceBooklist.save(entityBooklist);
            return "redirect:" + refererUrl;
        }
    }

    @GetMapping("/{id}")
    public String booklistDetail(@PathVariable("id") int id, Model model, HttpServletRequest request) {
        Optional<EntityBooklist> optionalEntityBooklist = serviceBooklist.findById(id);
        List<EntityComment> comments = serviceComment.findCommentsByBooklistId(id);

        if (optionalEntityBooklist.isPresent()) {
            EntityBooklist booklist = optionalEntityBooklist.get();

            model.addAttribute("id", id);
            model.addAttribute("booklist", booklist);
            model.addAttribute("comments", comments);
            model.addAttribute("likes", booklist.getLikes());

            List<EntityBook> books = serviceBooklistBook.findAllByBooklistId(id)
                    .stream().map(EntityBooklistBook::getBook).toList();
            model.addAttribute("books", books);

            return "booklist/detail";
        }

        return "redirect:/";
    }

    @PostMapping("/{id}/doDelete")
    public String doDeleteBooklist(@PathVariable("id") int id, HttpServletRequest request) {
        String refererUrl = Optional.ofNullable(request.getHeader("Referer")).orElse("/");

        if (serviceBooklist.findById(id).isPresent()) {
            serviceBooklist.deleteById(id);
        }

        return "redirect:" + refererUrl;
    }

    @PostMapping("/{id}/doEdit")
    public String doEditBooklist(@PathVariable("id") int id, Model model, HttpServletRequest request) {
        String refererUrl = Optional.ofNullable(request.getHeader("Referer")).orElse("/");

        Optional<EntityBooklist> optionalEntityBooklist = serviceBooklist.findById(id);

        if (optionalEntityBooklist.isPresent()) {
            EntityBooklist entityBooklist = optionalEntityBooklist.get();
            entityBooklist.setName(request.getParameter("name"));
            entityBooklist.setType(request.getParameter("type"));
            entityBooklist.setIntroduction(request.getParameter("introduction"));
            entityBooklist.setCover(
                    Optional.ofNullable(ImageManager.update(request, "cover"))
                            .filter(p -> !p.isEmpty())
                            .orElseGet(entityBooklist::getCover)
            );
            serviceBooklist.save(entityBooklist);
        }

        return "redirect:" + refererUrl;
    }

    @GetMapping("/{id}/manage")
    public String manage(@PathVariable("id") int id, Pageable pageable, Model model) {
        Page<EntityBooklistBook> booklistBooksPage = serviceBooklistBook.findAllByBooklistId(id, PageRequest.of(pageable.getPageNumber(), PAGE_SIZE, Sort.by("id").ascending()));
        List<EntityBooklistBook> booklistBooks = booklistBooksPage.getContent();
        List<List<TableCell>> rows = new ArrayList<>();

        int rank = 1;
        for (EntityBooklistBook booklistBook : booklistBooks) {
            List<TableCell> row = List.of(
                    new TableCell(String.valueOf(rank++)),
                    new TableCell(booklistBook.getBook().getName(), "/book/" + booklistBook.getBook().getId(), "GET"),
                    new TableCell("删除", "/booklist/" + booklistBook.getBooklist().getId() + "/doRemove/" + booklistBook.getBook().getId(), "POST")
            );
            rows.add(row);
        }

        int pre = booklistBooksPage.previousOrFirstPageable().getPageNumber();
        int next = booklistBooksPage.nextOrLastPageable().getPageNumber();

        model.addAttribute("current", pageable.getPageNumber() + 1);
        model.addAttribute("pre", pre);
        model.addAttribute("next", next);
        model.addAttribute("total", booklistBooksPage.getTotalPages());

        model.addAttribute("headers", new String[]{"编号", "书籍名", "删除"});
        model.addAttribute("rows", rows);

        model.addAttribute("id", id);

        Optional<EntityBooklist> optionalEntityBooklist = serviceBooklist.findById(id);
        if (optionalEntityBooklist.isPresent()) {
            EntityBooklist booklist = optionalEntityBooklist.get();
            model.addAttribute("booklist", booklist);
        }
        return "booklist/manage";
    }

    @PostMapping("/{id}/doAdd")
    public String doAddBook(@PathVariable("id") int id, HttpServletRequest request, Model model, RedirectAttributes redirectAttributes) {
        String refererUrl = Optional.ofNullable(request.getHeader("Referer")).orElse("/");
        model.addAttribute("refererUrl", refererUrl);

        String message = null;

        String isbn = request.getParameter("isbn");
        String bookName = request.getParameter("bookName");
        String author = request.getParameter("author");
        String publisher = request.getParameter("publisher");


        try {
            if (Objects.equals(isbn, "") || Objects.equals(bookName, "") || Objects.equals(author, "") || Objects.equals(publisher, "")) {
                throw new Exception("输入不能为空");
            }

            Optional<EntityBook> book = serviceBook.findByIsbn(isbn);
            if (book.isEmpty()) {
                throw new Exception("书籍不存在");
            }

            if (serviceBooklistBook.findByBooklistIdAndBookId(id, book.get().getId()).isPresent()) {
                throw new Exception("书单中已存在该书籍");
            }

            EntityBooklistBook entityBooklistBook = new EntityBooklistBook();
            entityBooklistBook.setBook(book.get());
            entityBooklistBook.setBooklist(
                    serviceBooklist.findById(id).orElseThrow(
                            () -> new RuntimeException("书单不存在")
                    )
            );

            serviceBooklistBook.save(entityBooklistBook);
        } catch (Exception e) {
            message = e.getMessage();
        }

        redirectAttributes.addFlashAttribute("message", message);
        return "redirect:" + refererUrl;
    }

    @PostMapping("/{booklistId}/doRemove/{bookId}")
    public String doRemoveBook(@PathVariable("bookId") int bookId, @PathVariable("booklistId") int booklistId, HttpServletRequest request) {
        Optional<EntityBooklistBook> booklistBook = serviceBooklistBook.findByBooklistIdAndBookId(booklistId, bookId);
        if (booklistBook.isPresent()) {
            serviceBooklistBook.deleteById(booklistBook.get().getId());
        }

        String refererUrl = request.getHeader("Referer");
        return "redirect:" + refererUrl;
    }

    @PostMapping("/{id}/doLike")
    public String likeBooklist(@PathVariable int id, HttpSession session, HttpServletRequest request) {
        String refererUrl = Optional.ofNullable(request.getHeader("Referer")).orElse("/");

        EntityBooklist booklist = serviceBooklist.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid booklist Id:" + id));
        EntityUser loginUser = (EntityUser) session.getAttribute("loginUser");
        Optional<EntityLiked> optionalEntityLike = serviceLiked.findByBooklistIdAndUserId(booklist.getId(), loginUser.getId());

        if (optionalEntityLike.isPresent()) {
            serviceLiked.deleteById(optionalEntityLike.get().getId());
        } else {
            EntityLiked entityLikes = new EntityLiked();
            entityLikes.setBooklist(booklist);
            entityLikes.setUser(loginUser);
            serviceLiked.save(entityLikes);
        }

        return "redirect:" + refererUrl;
    }

    @GetMapping("/search")
    public String searchBooklist(HttpServletRequest request, Model model, @RequestParam(value = "name", defaultValue = "") String name, @RequestParam(value = "type", defaultValue = "") String type, Pageable pageable) {
        Page<EntityBooklist> booklistsPage = serviceBooklist.findAllByNameContainingAndTypeContaining(name, type, PageRequest.of(pageable.getPageNumber(), PAGE_SIZE, Sort.by("id").ascending()));
        List<EntityBooklist> booklists = booklistsPage.getContent();

        int pre = booklistsPage.previousOrFirstPageable().getPageNumber();
        int next = booklistsPage.nextOrLastPageable().getPageNumber();

        model.addAttribute("current", pageable.getPageNumber() + 1);
        model.addAttribute("pre", pre);
        model.addAttribute("next", next);
        model.addAttribute("total", booklistsPage.getTotalPages());
        model.addAttribute("baseUrl", "/booklist/search?name=" + name + "&type=" + type + "&");

        model.addAttribute("booklists", booklists);
        model.addAttribute("name", name);
        model.addAttribute("type", type);
        return "booklist/search";
    }
}
