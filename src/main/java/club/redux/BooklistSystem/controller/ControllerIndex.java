package club.redux.BooklistSystem.controller;


import club.redux.BooklistSystem.entity.EntityBook;
import club.redux.BooklistSystem.entity.EntityBooklist;
import club.redux.BooklistSystem.service.ServiceBook;
import club.redux.BooklistSystem.service.ServiceBooklist;
import club.redux.BooklistSystem.service.ServiceLiked;
import club.redux.BooklistSystem.util.ImageManager;
import club.redux.BooklistSystem.util.RandomSelection;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("")
public class ControllerIndex {

    private final ServiceBook serviceBook;
    private final ServiceBooklist serviceBooklist;

    private final ServiceLiked serviceLiked;

    @Autowired
    public ControllerIndex(ServiceBook serviceBook, ServiceBooklist serviceBooklist, ServiceLiked serviceLiked) {
        this.serviceBook = serviceBook;
        this.serviceBooklist = serviceBooklist;
        this.serviceLiked = serviceLiked;
    }

    @GetMapping("/")
    public String index(Model model) {
        List<EntityBooklist> booklists = RandomSelection.getRandomElements(serviceBooklist.findAll(), 4, false);
        List<EntityBook> books = RandomSelection.getRandomElements(serviceBook.findAll(), 4, false);

        model.addAttribute("booklists", booklists);
        model.addAttribute("books", books);
        model.addAttribute("serviceLike", serviceLiked);
        return "index";
    }

    @GetMapping("/img/{filename}")
    public ResponseEntity<byte[]> getImage(@PathVariable String filename) {
        Optional<byte[]> image = ImageManager.getImage(filename);

        if (image.isPresent()) {
            HttpHeaders headers = new HttpHeaders();
            String extension = filename.substring(filename.lastIndexOf(".") + 1);
            switch (extension.toLowerCase()) {
                case "jpg" -> headers.setContentType(MediaType.IMAGE_JPEG);
                case "png" -> headers.setContentType(MediaType.IMAGE_PNG);
                case "gif" -> headers.setContentType(MediaType.IMAGE_GIF);
                default -> headers.setContentType(MediaType.APPLICATION_OCTET_STREAM);
            }
            return ResponseEntity.ok().headers(headers).body(image.get());
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/404")
    public String notFound() {
        return "/error/404";
    }
}
