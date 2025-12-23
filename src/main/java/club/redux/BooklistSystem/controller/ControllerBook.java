package club.redux.BooklistSystem.controller;

import club.redux.BooklistSystem.entity.EntityBook;
import club.redux.BooklistSystem.entity.EntityBooklistBook;
import club.redux.BooklistSystem.entity.EntityComment;
import club.redux.BooklistSystem.service.ServiceBook;
import club.redux.BooklistSystem.service.ServiceBooklistBook;
import club.redux.BooklistSystem.service.ServiceComment;
import club.redux.BooklistSystem.service.ServiceUser;
import club.redux.BooklistSystem.util.ImageManager;
import club.redux.BooklistSystem.util.TableCell;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/book")
public class ControllerBook {
    private final ServiceBook serviceBook;

    private final ServiceUser serviceUser;

    private final ServiceComment serviceComment;

    private final ServiceBooklistBook serviceBooklistBook;
    private final int PAGE_SIZE = 15;

    @Autowired
    public ControllerBook(ServiceBook serviceBlog, ServiceUser serviceUser, ServiceComment serviceComment, ServiceBooklistBook serviceBooklistBook) {
        this.serviceBook = serviceBlog;
        this.serviceUser = serviceUser;
        this.serviceComment = serviceComment;
        this.serviceBooklistBook = serviceBooklistBook;
    }

    @PostMapping("/doCreate")
    public String doCreateBook(HttpServletRequest request, RedirectAttributes redirectAttributes) {

        EntityBook entityBook = new EntityBook();

        entityBook.setIsbn(request.getParameter("isbn"));
        entityBook.setName(request.getParameter("name"));
        entityBook.setIntroduction(request.getParameter("introduction"));
        entityBook.setPress(request.getParameter("press"));
        entityBook.setAuthor(request.getParameter("author"));

        entityBook.setCover(
                Optional.ofNullable(ImageManager.update(request, "cover"))
                        .filter(p -> !p.isEmpty())
                        .orElse(ImageManager.DEFAULT_IMAGE)
        );

        if (serviceBook.findByIsbn(entityBook.getIsbn()).isPresent()) {
            redirectAttributes.addFlashAttribute("message", "书籍已存在！");
            return "redirect:/book/create";
        }

        serviceBook.save(entityBook);
        return "redirect:/administrator/books";
    }

    @GetMapping("/{id}")
    public String bookDetail(@PathVariable("id") int id, Model model, HttpServletRequest request) {
        Optional<EntityBook> optionalEntityBook = serviceBook.findById(id);
        List<EntityComment> comments = serviceComment.findCommentsByBookId(id);

        if (optionalEntityBook.isPresent()) {
            EntityBook book = optionalEntityBook.get();
            model.addAttribute("book", book);

            if (comments.size() != 0) {
                model.addAttribute("comments", comments);
            }

            return "book/detail";
        }

        return "redirect:/";
    }

    @PostMapping("/{id}/doDelete")
    public String doDeleteBooklist(@PathVariable("id") int id, HttpServletRequest request) {
        String refererUrl = Optional.ofNullable(request.getHeader("Referer")).orElse("/");

        if (serviceBook.findById(id).isPresent()) {
            serviceBook.deleteById(id);
        }

        return "redirect:" + refererUrl;
    }

    //    未完成
    @GetMapping("/{id}/edit")
    public String edit(@PathVariable("id") int id, Pageable pageable, Model model) {

        Page<EntityBooklistBook> booklistBooksPage = serviceBooklistBook.findAllByBooklistId(id, PageRequest.of(pageable.getPageNumber(), PAGE_SIZE, Sort.by("id").ascending()));
        List<EntityBooklistBook> booklistBooks = booklistBooksPage.getContent();
        List<List<TableCell>> rows = new ArrayList<>();

        int rank = 1;
        for (EntityBooklistBook booklistBook : booklistBooks) {
            List<TableCell> row = List.of(
                    new TableCell(String.valueOf(rank++)),
                    new TableCell(booklistBook.getBook().getName()),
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

        model.addAttribute("booklistId", id);
        return "booklist/edit";
    }

    @GetMapping("/search")
    public String searchBook(HttpServletRequest request, Model model, @RequestParam(value = "name", defaultValue = "") String name, @RequestParam(value = "type", defaultValue = "") String type, Pageable pageable) {
        Page<EntityBook> booksPage = serviceBook.findAllByNameContaining(name, PageRequest.of(pageable.getPageNumber(), PAGE_SIZE, Sort.by("id").ascending()));
        List<EntityBook> books = booksPage.getContent();

        int pre = booksPage.previousOrFirstPageable().getPageNumber();
        int next = booksPage.nextOrLastPageable().getPageNumber();

        model.addAttribute("current", pageable.getPageNumber() + 1);
        model.addAttribute("pre", pre);
        model.addAttribute("next", next);
        model.addAttribute("total", booksPage.getTotalPages());
        model.addAttribute("baseUrl", "/book/search?name=" + name + "&type=" + type + "&");

        model.addAttribute("books", books);
        model.addAttribute("name", name);
        model.addAttribute("type", type);
        return "book/search";
    }
}
