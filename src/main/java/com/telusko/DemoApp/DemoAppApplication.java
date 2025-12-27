package com.telusko.DemoApp;

import com.telusko.DemoApp.Genres.Genre;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class DemoAppApplication {
    public static void main(String[] args) {
        SpringApplication.run(DemoAppApplication.class, args);

/*Book book = new Book("1984", "103", Genre.POLITICAL, "George Orwell", 1955, 200, 14.99);
Comic comic = new Comic("Batman", "100", Genre.ADVENTURE, 10.99);
book.display();
comic.display();
book.borrow();
book.giveback();
*/
}
}