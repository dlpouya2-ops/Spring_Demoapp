package com.telusko.DemoApp.Controller;

import com.telusko.DemoApp.Book;
import com.telusko.DemoApp.Service.BookService;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api/books")
public class BookController {

private final BookService service;
public BookController(BookService service){this.service = service;}

@GetMapping
public List<Book> getAllBooks() {return service.findall();}

@GetMapping("/{id}")
public Book getByISbn(@PathVariable Long id) {return service.findByIsbn(id);}

@PostMapping
public Book addBook(@RequestBody Book book) {return service.add(book);}

@PutMapping("/{id}")
public Book updateBook(@PathVariable Long id, @RequestParam double price) {return service.update(id, price);}

@DeleteMapping("/{id}")
public void deleteBook(@PathVariable Long id) {service.delete(id);}

}