package com.example.spring_session8.controller;

import com.example.spring_session8.models.dto.BookCreateDTO;
import com.example.spring_session8.models.dto.BookUpdateStockDTO;
import com.example.spring_session8.models.entity.Book;
import com.example.spring_session8.service.BookService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/books")
public class BookController {

    @Autowired
    private BookService bookService;

    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<?> createBook(@ModelAttribute BookCreateDTO dto) {
        try {
            if (dto.getCoverImage() == null || dto.getCoverImage().isEmpty()) {
                return ResponseEntity.badRequest().body("Vui lòng tải lên ảnh bìa sách!");
            }

            Book savedBook = bookService.createBook(dto);
            return ResponseEntity.status(HttpStatus.CREATED).body(savedBook);

        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Lỗi khi thêm sách: " + e.getMessage());
        }
    }
    @PatchMapping("/update/{id}")
    public ResponseEntity<?> updateBookStock(
            @PathVariable Long id,
            @Valid @RequestBody BookUpdateStockDTO dto) {

        Book updatedBook = bookService.updateBook(id, dto);
        return ResponseEntity.ok(updatedBook);
    }
    @GetMapping("/{id}")
    public ResponseEntity<Book> getBookById(@PathVariable Long id) {
        Book book = bookService.getBookById(id);
        return ResponseEntity.ok(book);
    }
}