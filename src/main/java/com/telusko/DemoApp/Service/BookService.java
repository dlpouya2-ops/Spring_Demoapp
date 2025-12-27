package com.telusko.DemoApp.Service;

import com.telusko.DemoApp.Book;
import com.telusko.DemoApp.Repository.BookRepository;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class BookService {
private final BookRepository repo;
public BookService(BookRepository repo) {this.repo = repo;}

public List<Book> findall() {return repo.findAll();}

public Book add(Book book){
    try{
         return repo.save(book);
    }catch (DataIntegrityViolationException e){
        throw new IllegalStateException("We have a book with this isbn");
    }
}

public void delete(Long id){
    if(!repo.existsById(id)){
        throw new NoSuchElementException("Book not found");
    }
     repo.deleteById(id);
}

public Book update(Long id, double newprice){
    if(newprice <= 0) {throw new IllegalStateException("price must be positive");}

   Book book = repo.findById(id).orElseThrow(() ->new NoSuchElementException("we dont have any book with this isbn"));
    book.setPrice(newprice);
    return repo.save(book);
}

public Book findByIsbn(Long id) {return repo.findById(id).orElseThrow(() -> new RuntimeException("oh sorry we dont have this book"));}

public void borrow(Long id){
    Book book = repo.findById(id).orElseThrow(() -> new RuntimeException("Cant find it"));
    book.borrow();
    repo.save(book);
}

public void giveBack(Long id){
    Book book = repo.findById(id).orElseThrow(() -> new RuntimeException("cant find it"));
    book.giveback();
}}