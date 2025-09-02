package com.trainibit.bookfinder.service;

import com.trainibit.bookfinder.model.Book;

import java.util.List;

public interface BookService {
    List<Book> findAll();
    List<Book> getById(int id);
    String save(Book book);
}
