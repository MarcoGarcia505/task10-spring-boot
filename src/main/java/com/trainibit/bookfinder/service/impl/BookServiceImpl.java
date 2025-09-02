package com.trainibit.bookfinder.service.impl;

import com.trainibit.bookfinder.model.Book;
import com.trainibit.bookfinder.service.BookService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class BookServiceImpl implements BookService {

    private List<Book> books = new ArrayList<>(List.of(
            new Book(1, "El quijote", "Miguel Cervantes"),
            new Book(2,"Cien anios Soledad", "Garcia Marquez"),
            new Book(3, "Rayuela", "Julio Cortazar"),
            new Book(4, "Oliver Twist", "Charles Dickens")
    ));

    @Override
    public List<Book> findAll() {
        return books;
    }

    @Override
    public List<Book> getById(int id) {
        // OPTION 1
        //for(Book book: books){
        //  if (book.getId() == id ){
        //    return List.of(book);
        //  }
        //}
        //
        // return List.of();

        return books.stream().filter(book -> book.getId() == id).toList();
    }

    @Override
    public String save(Book book) {
        books.add(book);
        return "Book Saved";
    }
}
