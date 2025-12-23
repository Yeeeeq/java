package club.redux.BooklistSystem.controller;

import club.redux.BooklistSystem.entity.EntityAdministrator;
import club.redux.BooklistSystem.entity.EntityBook;
import club.redux.BooklistSystem.entity.EntityBooklist;
import club.redux.BooklistSystem.service.ServiceAdministrator;
import club.redux.BooklistSystem.service.ServiceBook;
import club.redux.BooklistSystem.service.ServiceBooklist;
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
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;


@Controller
@RequestMapping("/administrator")
public class ControllerAdministrator {
    private final ServiceAdministrator serviceAdministrator;
    private final ServiceBooklist serviceBooklist;

    private final ServiceBook serviceBook;

    private final int PAGE_SIZE = 4;

    @Autowired
    public ControllerAdministrator(ServiceAdministrator serviceAdministrator, ServiceBooklist serviceBooklist, ServiceBook serviceBook) {
        this.serviceAdministrator = serviceAdministrator;
        this.serviceBooklist = serviceBooklist;
        this.serviceBook = serviceBook;
    }

    @GetMapping("/login")
    public String login() {
        return "administrator/login";
    }

    /**
     * 登录处理方法
     *
     * @param request HTTP请求对象
     * @return 登录成功重定向至首页，否则重定向至登录页
     */
    @PostMapping("/doLogin")
    public String doLogin(HttpServletRequest request, RedirectAttributes redirectAttributes) {
        String username = request.getParameter("username");
        String password = request.getParameter("password");
        Optional<EntityAdministrator> entityAdministrator = serviceAdministrator.findByUsername(username);

        if (entityAdministrator.isPresent() && entityAdministrator.get().getPassword().equals(password)) {
            request.getSession().setAttribute("loginAdministrator", entityAdministrator.get());
            return "redirect:/";
        } else {
            redirectAttributes.addFlashAttribute("message", "用户名或密码错误");
            return "redirect:/administrator/login";
        }
    }

    @GetMapping("/register")
    public String register() {
        return "administrator/register";
    }

    /**
     * 注册处理方法
     *
     * @param request HTTP请求对象
     * @return 注册成功重定向至登录页，否则重定向至注册页
     */
    @RequestMapping("/doRegister")
    public String doRegister(RedirectAttributes redirectAttributes, HttpServletRequest request) {
        String administratorName = request.getParameter("username");
        String administratorPasswd = request.getParameter("password");

        if (serviceAdministrator.findByUsername(administratorName).isPresent()) {
            redirectAttributes.addFlashAttribute("message", "管理员已存在");
            return "redirect:/administrator/register";
        } else {
            EntityAdministrator entityAdministrator = new EntityAdministrator();
            entityAdministrator.setUsername(administratorName);
            entityAdministrator.setPassword(administratorPasswd);

            serviceAdministrator.save(entityAdministrator);
            return "redirect:/administrator/login";
        }
    }

    @GetMapping("/password")
    public String changePassword() {
        return "administrator/password";
    }

    @RequestMapping("/doPassword")
    public String doChangePassword(HttpServletRequest request, HttpSession session, RedirectAttributes redirectAttributes) {

        String oldPassword = request.getParameter("oldPassword");
        String newPassword = request.getParameter("newPassword");
        String confirmNewPassword = request.getParameter("confirmNewPassword");

        EntityAdministrator loginAdministrator = (EntityAdministrator) session.getAttribute("loginAdministrator");
        if (!newPassword.equals(confirmNewPassword)) {
            redirectAttributes.addFlashAttribute("message", "两次密码不一致");
            return "redirect:/administrator/password";
        }

        if (!oldPassword.equals(loginAdministrator.getPassword())) {
            redirectAttributes.addFlashAttribute("message", "原始密码错误");
            return "redirect:/administrator/password";
        }

        loginAdministrator.setPassword(newPassword);
        serviceAdministrator.save(loginAdministrator);
        return "redirect:/administrator/profile";
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/";
    }

    @GetMapping("/edit")
    public String editAdministrator() {
        return "administrator/edit";
    }

    @PostMapping("/doEdit")
    public String doEdit(HttpServletRequest request, HttpSession session) {
        EntityAdministrator loginAdministrator = (EntityAdministrator) session.getAttribute("loginAdministrator");

        loginAdministrator.setUsername(request.getParameter("username"));
        serviceAdministrator.save(loginAdministrator);

        return "redirect:/administrator/profile";
    }

    @GetMapping("/profile")
    public String administratorProfile() {
        return "administrator/profile";
    }


    @GetMapping("/booklists")
    public String administratorBooklists(Pageable pageable, Model model) {

        Page<EntityBooklist> booklistPage = serviceBooklist.findAll(PageRequest.of(pageable.getPageNumber(), 3, Sort.by("id").ascending()));
        List<EntityBooklist> booklists = booklistPage.getContent();

        List<List<TableCell>> rows = new ArrayList<>();

        int number = 1;
        for (EntityBooklist booklist : booklists) {
            List<TableCell> row = List.of(
                    new TableCell(String.valueOf(number++)),
                    new TableCell(booklist.getName(), "/booklist/" + booklist.getId(), "GET"),
                    new TableCell("删除", "/booklist/" + booklist.getId() + "/doDelete", "POST")
            );
            rows.add(row);
        }

        int pre = booklistPage.previousOrFirstPageable().getPageNumber();
        int next = booklistPage.nextOrLastPageable().getPageNumber();

        model.addAttribute("current", pageable.getPageNumber() + 1);
        model.addAttribute("pre", pre);
        model.addAttribute("next", next);
        model.addAttribute("total", booklistPage.getTotalPages());

        model.addAttribute("headers", new String[]{"编号", "书单名", "删除"});
        model.addAttribute("rows", rows);
        return "administrator/booklists";
    }

    @GetMapping("/books")
    public String administratorBooks(Pageable pageable, Model model) {

        Page<EntityBook> bookPage = serviceBook.findAllByPage(PageRequest.of(pageable.getPageNumber(), 3, Sort.by("id").ascending()));
        List<EntityBook> books = bookPage.getContent();

        List<List<TableCell>> rows = new ArrayList<>();

        int number = 1;
        for (EntityBook book : books) {
            List<TableCell> row = List.of(
                    new TableCell(String.valueOf(number++)),
                    new TableCell(book.getName(), "/book/" + book.getId(), "GET"),
                    new TableCell("删除", "/book/" + book.getId() + "/doDelete", "POST")
            );
            rows.add(row);
        }

        int pre = bookPage.previousOrFirstPageable().getPageNumber();
        int next = bookPage.nextOrLastPageable().getPageNumber();

        model.addAttribute("current", pageable.getPageNumber() + 1);
        model.addAttribute("pre", pre);
        model.addAttribute("next", next);
        model.addAttribute("total", bookPage.getTotalPages());

        model.addAttribute("headers", new String[]{"编号", "书名", "删除"});
        model.addAttribute("rows", rows);
        return "administrator/books";
    }
}
