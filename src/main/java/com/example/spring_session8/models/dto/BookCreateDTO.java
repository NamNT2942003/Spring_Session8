package com.example.spring_session8.models.dto;

import lombok.Data;
import org.springframework.web.multipart.MultipartFile;

@Data
public class BookCreateDTO {
    private String title;
    private String author;
    private Integer stock;

    // File ảnh được gửi lên từ form-data
    private MultipartFile coverImage;
}