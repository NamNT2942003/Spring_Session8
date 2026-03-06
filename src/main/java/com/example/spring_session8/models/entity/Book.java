package com.example.spring_session8.models.entity;
import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "books")
public class Book {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String author;
    private Integer stock;

    // Lưu đường dẫn ảnh (vd: uploads/anh-bia.jpg)
    private String coverUrl;
}