package com.example.spring_session8.service.impl;

import com.example.spring_session8.exceptions.ResourceNotFoundException;
import com.example.spring_session8.models.dto.BookCreateDTO;
import com.example.spring_session8.models.dto.BookUpdateStockDTO;
import com.example.spring_session8.models.entity.Book;
import com.example.spring_session8.repository.BookRepository;
import com.example.spring_session8.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.UUID;

@Service
public class BookServiceImpl implements BookService {

    @Autowired
    private BookRepository bookRepository;

    private final String UPLOAD_DIR = "uploads/";

    @Override
    public Book createBook(BookCreateDTO dto) throws IOException {
        Path uploadPath = Paths.get(UPLOAD_DIR);
        if (!Files.exists(uploadPath)) {
            Files.createDirectories(uploadPath);
        }

        String coverUrl = null;

        if (dto.getCoverImage() != null && !dto.getCoverImage().isEmpty()) {
            String originalFilename = StringUtils.cleanPath(dto.getCoverImage().getOriginalFilename());
            String uniqueFilename = UUID.randomUUID().toString() + "_" + originalFilename;
            Path filePath = uploadPath.resolve(uniqueFilename);

            Files.copy(dto.getCoverImage().getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);
            coverUrl = UPLOAD_DIR + uniqueFilename;
        }

        Book book = new Book();
        book.setTitle(dto.getTitle());
        book.setAuthor(dto.getAuthor());
        book.setStock(dto.getStock());
        book.setCoverUrl(coverUrl);

        return bookRepository.save(book);
    }
    @Override
    public Book updateBook(Long id, BookUpdateStockDTO dto) {
        // Tìm sách, nếu không thấy thì ném ngoại lệ ngay lập tức
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy sách với ID: " + id));

        // Cập nhật trường duy nhất được yêu cầu
        book.setStock(dto.getStock());

        // Lưu lại nước đi
        return bookRepository.save(book);
    }
    @Override
    public Book getBookById(Long id) {
        // Tái sử dụng lại logic cũ: Tìm không thấy là ném lỗi ngay
        return bookRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy sách với ID: " + id));
    }
}