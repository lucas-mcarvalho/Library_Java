package com.lib.library.services;


import com.lib.library.models.Book;
import com.lib.library.repository.bookRepository;
import com.lib.library.services.exceptions.bookException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class bookService {


    @Autowired
    private bookRepository  repository;


    public void create(Book book){
        repository.save(book);
    }

    public void delete(Long id){
        findByid(id);
        repository.deleteById(id);

    }

    public void update(Long id, Book book){
        if(findByid(id)!=null){
            Book book1 = findByid(id);
            book1.setAuthor(book.getAuthor());
            book1.setDescription(book.getDescription());
            book1.setTitle(book.getTitle());
            repository.save(book1);
        }else{
            throw new bookException("Id nao encontrado para update!");
        }
    }


    public List<Book> findAll(){
        return repository.findAll();
    }

    public Book findByid(Long id){
        Optional<Book> obj = repository.findById(id);
        return obj.orElseThrow(() -> new bookException("Id nao encontrado!"));
    }

}
