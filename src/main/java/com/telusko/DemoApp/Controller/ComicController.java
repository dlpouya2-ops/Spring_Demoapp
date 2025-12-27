package com.telusko.DemoApp.Controller;

import com.telusko.DemoApp.Comic;
import com.telusko.DemoApp.Service.ComicService;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api/comics")
public class ComicController {

private final ComicService service;
public ComicController(ComicService service) {this.service = service;}

@GetMapping
public List<Comic> getAllComics() {return service.findall();}

@GetMapping("/{id}")
public Comic getByIsbn(@PathVariable Long id) {return service.findByIsbn(id);}

@PostMapping
public Comic addComic(@RequestBody Comic comic) {return service.add(comic);}

@PutMapping("/{id}")
public Comic updateComic(@PathVariable Long id,@RequestParam double price){return service.update(id, price);}

@DeleteMapping("/{id}")
public void deleteComimc(@PathVariable Long id) {service.delete(id);}

}