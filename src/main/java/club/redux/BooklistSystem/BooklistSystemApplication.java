package club.redux.BooklistSystem;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.web.servlet.ServletComponentScan;

@ServletComponentScan
@SpringBootApplication
public class BooklistSystemApplication {

    public static void main(String[] args) {
        SpringApplication.run(BooklistSystemApplication.class, args);
    }

}
