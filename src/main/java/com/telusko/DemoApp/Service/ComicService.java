package com.telusko.DemoApp.Service;

import com.telusko.DemoApp.Comic;
import com.telusko.DemoApp.Repository.ComicRepository;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class ComicService {
private final ComicRepository repo;
public ComicService(ComicRepository repo) {this.repo = repo;}

public List<Comic> findall() {return repo.findAll();}

public Comic add(Comic comic){
    try{
        return repo.save(comic);
    }catch (DataIntegrityViolationException e) {
        throw new IllegalArgumentException("We have this comic already");
    }
}

public void delete(Long id){
    if(!repo.existsById(id)){
        throw new RuntimeException("Comic not found");
    }
    repo.deleteById(id);
}
public Comic update(Long id, double newprice){
    if(newprice <= 0) {throw new IllegalArgumentException("price cant be negative");}

    Comic comic = repo.findById(id).orElseThrow(() -> new NoSuchElementException("we dont have any comic with this isbn"));
    comic.setPrice(newprice);
   return repo.save(comic);
}

public Comic findByIsbn(Long id) {return repo.findById(id).orElseThrow(() -> new RuntimeException("oh sorry we dont have this comic"));}

}