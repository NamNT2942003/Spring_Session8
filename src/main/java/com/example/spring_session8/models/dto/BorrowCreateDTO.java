package com.example.spring_session8.models.dto;

import com.example.spring_session8.annotations.ExistingBookId;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class BorrowCreateDTO {

    @NotBlank(message = "Tên người dùng không được để trống")
    private String username;

    @NotNull(message = "Mã sách không được để trống")
    @ExistingBookId // Kích hoạt Custom Validation tại đây
    private Long bookId;
}