package com.lib.library.controllers;


import com.lib.library.models.Book;
import com.lib.library.services.bookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/books")
public class bookController {


    @Autowired
    private bookService service;


    @GetMapping
    public ResponseEntity<List<Book>> getAll(){
        List<Book> list = service.findAll();
        return ResponseEntity.ok().body(list);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Book> getbyId(@PathVariable Long id){
        return ResponseEntity.ok().body(service.findByid(id));
    }

    @PostMapping
    public ResponseEntity<Book> create(@RequestBody Book book){
        service.create(book);
        URI uri = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}").buildAndExpand(book.getId()).toUri();
        return  ResponseEntity.created(uri).body(book);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Book> delete(@PathVariable Long id){
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<Book> update(@PathVariable Long id,@RequestBody Book book){
        service.update(id,book);
        return ResponseEntity.ok().body(book);
    }

}
