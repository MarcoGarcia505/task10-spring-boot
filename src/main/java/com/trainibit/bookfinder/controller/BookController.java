package com.trainibit.bookfinder.controller;

import com.trainibit.bookfinder.model.Book;
import com.trainibit.bookfinder.service.impl.BookServiceImpl;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/books")
public class BookController{

    private static final Logger logger = LoggerFactory.getLogger(BookController.class);

    @Autowired
    private BookServiceImpl bookService;

    @GetMapping()
    public List<Book> getBooks(){
        logger.info("Get all books");
        return bookService.findAll();
    }

    @GetMapping("/{id}")
    public List<Book> getBookById(@PathVariable int id){
        return bookService.getById(id);
    }

    @PostMapping()
    public String saveBook(@RequestBody Book book){
        return bookService.save(book);
    }

}