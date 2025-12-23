package club.redux.BooklistSystem.controller;

import club.redux.BooklistSystem.entity.EntityComment;
import club.redux.BooklistSystem.entity.EntityUser;
import club.redux.BooklistSystem.service.ServiceBook;
import club.redux.BooklistSystem.service.ServiceBooklist;
import club.redux.BooklistSystem.service.ServiceComment;
import club.redux.BooklistSystem.service.ServiceUser;
import club.redux.BooklistSystem.util.LogPrinter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@Controller
@RequestMapping("/comment")
public class ControllerComment {

    private final ServiceComment serviceComment;

    private final ServiceBooklist serviceBooklist;

    private final ServiceBook serviceBook;

    private final ServiceUser serviceUser;

    @Autowired
    public ControllerComment(ServiceComment serviceComment, ServiceUser serviceUser, ServiceBooklist serviceBooklist, ServiceBook serviceBook) {
        this.serviceComment = serviceComment;
        this.serviceBooklist = serviceBooklist;
        this.serviceBook = serviceBook;
        this.serviceUser = serviceUser;
    }

    @PostMapping("/doPost")
    public String doPostComment(HttpServletRequest request, HttpSession session, @RequestParam("book") Optional<Integer> bookId, @RequestParam("booklist") Optional<Integer> booklistId) {
        String refererUrl = Optional.ofNullable(request.getHeader("Referer")).orElse("/");

        EntityUser loginUser = (EntityUser) session.getAttribute("loginUser");

        EntityComment entityComment = new EntityComment();
        entityComment.setContent(request.getParameter("content"));

        try {
            loginUser = Optional.ofNullable(loginUser)
                    .flatMap(user -> serviceUser.findById(user.getId()))
                    .orElseThrow(() -> new Exception("未找到登录用户"));

            entityComment.setUser(loginUser);

            if (bookId.isPresent() == booklistId.isPresent()) {
                throw new Exception("bookId和booklistId不能同时存在");
            }

            if (bookId.isPresent()) {
                entityComment.setBook(serviceBook.findById(bookId.get()).orElse(null));
            } else {
                entityComment.setBooklist(serviceBooklist.findById(booklistId.get()).orElse(null));
            }

            serviceComment.save(entityComment);
        } catch (Exception e) {
            LogPrinter.Err.printLine("评论添加失败", e.getMessage());
        }

        return "redirect:" + refererUrl;
    }

    @GetMapping("/{id}/doDelete")
    public String doDeleteComment(@PathVariable("id") int id, HttpServletRequest request) {
        String refererUrl = Optional.ofNullable(request.getHeader("Referer")).orElse("/");
        serviceComment.deleteById(id);
        return "redirect:" + refererUrl;
    }


}
