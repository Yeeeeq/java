package club.redux.BooklistSystem.controller;


import club.redux.BooklistSystem.entity.EntityBooklist;
import club.redux.BooklistSystem.entity.EntityUser;
import club.redux.BooklistSystem.service.ServiceBooklist;
import club.redux.BooklistSystem.service.ServiceLiked;
import club.redux.BooklistSystem.service.ServiceUser;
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
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/user")
public class ControllerUser {

    private final ServiceUser serviceUser;
    private final ServiceBooklist serviceBooklist;

    private final ServiceLiked serviceLiked;

    @Autowired
    public ControllerUser(ServiceUser serviceUser, ServiceBooklist serviceBooklist, ServiceLiked serviceLiked) {
        this.serviceUser = serviceUser;
        this.serviceBooklist = serviceBooklist;
        this.serviceLiked = serviceLiked;
    }

    private final int PAGE_SIZE = 9;

    @GetMapping("/login")
    public String login(HttpSession session) {
        if (session.getAttribute("loginUser") != null || session.getAttribute("loginAdministrator") != null) {
            return "redirect:/";
        }
        return "user/login";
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
        Optional<EntityUser> EntityUser = serviceUser.findByUsernameAndPassword(username, password);
        if (EntityUser.isPresent() && EntityUser.get().getPassword().equals(password)) {
            request.getSession().setAttribute("loginUser", EntityUser.get());
            return "redirect:/";
        } else {
            redirectAttributes.addFlashAttribute("message", "用户名或密码错误");
            return "redirect:/user/login";
        }
    }

    @GetMapping("/register")
    public String register() {
        return "user/register";
    }

    /**
     * 注册处理方法
     *
     * @param request HTTP请求对象
     * @return 注册成功重定向至登录页，否则重定向至注册页
     */
    @PostMapping("/doRegister")
    public String doRegister(RedirectAttributes redirectAttributes, HttpServletRequest request) {
        EntityUser entityUser = new EntityUser();
        entityUser.setUsername(request.getParameter("username"));
        entityUser.setPassword(request.getParameter("password"));
        entityUser.setGender(request.getParameter("gender"));
        entityUser.setEmail(request.getParameter("email"));
        entityUser.setPhone(request.getParameter("phone"));
        entityUser.setPhoto(
                Optional.ofNullable(ImageManager.update(request, "photo"))
                        .filter(p -> !p.isEmpty())
                        .orElse(ImageManager.DEFAULT_IMAGE)
        );

        if (serviceUser.findByUsername(entityUser.getUsername()).isPresent()) {
            redirectAttributes.addFlashAttribute("message", "用户名已存在");
            return "redirect:/user/register";
        } else {
            serviceUser.save(entityUser);
            return "redirect:/user/login";
        }
    }

    @GetMapping("/profile")
    public String userProfile(Pageable pageable, HttpSession session, Model model) {
        EntityUser entityUser = (EntityUser) session.getAttribute("loginUser");
        Page<EntityBooklist> booklistPage = serviceBooklist.findAllByUserId(entityUser.getId(), PageRequest.of(pageable.getPageNumber(), PAGE_SIZE, Sort.by("id").ascending()));
        List<EntityBooklist> booklists = booklistPage.getContent();

        int pre = booklistPage.previousOrFirstPageable().getPageNumber();
        int next = booklistPage.nextOrLastPageable().getPageNumber();

        model.addAttribute("pre", pre);
        model.addAttribute("next", next);
        model.addAttribute("current", booklistPage.getPageable().getPageNumber() + 1);
        model.addAttribute("total", booklistPage.getTotalPages());

        model.addAttribute("booklists", booklists);
        model.addAttribute("serviceLike", serviceLiked);
        return "user/profile";
    }

    @GetMapping("/edit")
    public String editUser() {
        return "user/edit";
    }

    @PostMapping("/doEdit")
    public String doEditUser(HttpServletRequest request, HttpSession session) {
        EntityUser loginUser = (EntityUser) session.getAttribute("loginUser");

        loginUser.setUsername(request.getParameter("username"));
        loginUser.setGender(request.getParameter("gender"));
        loginUser.setEmail(request.getParameter("email"));
        loginUser.setPhone(request.getParameter("phone"));
        loginUser.setPhoto(
                Optional.ofNullable(ImageManager.update(request, "photo"))
                        .filter(p -> !p.isEmpty())
                        .orElseGet(loginUser::getPhoto)
        );
        serviceUser.save(loginUser);

        return "redirect:/user/profile";
    }

    @GetMapping("/password")
    public String changePassword() {
        return "user/password";
    }

    @RequestMapping("/doPassword")
    public String doChangePassword(HttpServletRequest request, HttpSession session, RedirectAttributes redirectAttributes) {

        String oldPassword = request.getParameter("oldPassword");
        String newPassword = request.getParameter("newPassword");
        String confirmNewPassword = request.getParameter("confirmNewPassword");

        EntityUser loginUser = (EntityUser) session.getAttribute("loginUser");
        if (!newPassword.equals(confirmNewPassword)) {
            redirectAttributes.addFlashAttribute("message", "两次密码不一致");
            return "redirect:/user/password";
        }

        if (!oldPassword.equals(loginUser.getPassword())) {
            redirectAttributes.addFlashAttribute("message", "原始密码错误");
            return "redirect:/user/password";
        }

        loginUser.setPassword(newPassword);
        serviceUser.save(loginUser);
        return "redirect:/user/profile";
    }

    @GetMapping("/logout")
    public String logout(HttpSession session, HttpServletRequest request) {
        request.getSession().invalidate();
        return "redirect:/";
    }


    @GetMapping("/booklists")
    public String userBooklists(Pageable pageable, HttpSession session, Model model) {

        EntityUser entityUser = (EntityUser) session.getAttribute("loginUser");
        Page<EntityBooklist> booklistPage = serviceBooklist.findAllByUserId(entityUser.getId(), PageRequest.of(pageable.getPageNumber(), PAGE_SIZE, Sort.by("id").ascending()));
        List<EntityBooklist> booklists = booklistPage.getContent();

        List<List<TableCell>> rows = new ArrayList<>();

        int rank = 1;
        for (EntityBooklist booklist : booklists) {
            List<TableCell> row = List.of(
                    new TableCell(String.valueOf(rank++)),
                    new TableCell(booklist.getName(), "/booklist/" + booklist.getId(), "GET"),
                    new TableCell("管理", "/booklist/" + booklist.getId() + "/manage", "GET"),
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

        model.addAttribute("headers", new String[]{"编号", "书单名", "管理", "删除"});
        model.addAttribute("rows", rows);
        return "user/booklists";
    }

}



