package com.example.spring_session8.service;


import com.example.spring_session8.models.dto.BookCreateDTO;
import com.example.spring_session8.models.dto.BookUpdateStockDTO;
import com.example.spring_session8.models.entity.Book;

import java.io.IOException;

public interface BookService {
    Book createBook(BookCreateDTO dto) throws IOException;
    Book updateBook(Long id, BookUpdateStockDTO dto);
    Book getBookById(Long id);
}