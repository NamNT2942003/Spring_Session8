package com.example.spring_session8.controller;


import com.example.spring_session8.models.dto.BorrowCreateDTO;
import com.example.spring_session8.models.entity.Borrow;
import com.example.spring_session8.service.BorrowService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/borrows")
public class BorrowController {

    @Autowired
    private BorrowService borrowService;

    @PostMapping
    public ResponseEntity<?> createBorrow(@Valid @RequestBody BorrowCreateDTO dto) {
        // Dữ liệu đã sạch (bookId tồn tại, username không rỗng)
        // Giao lại toàn bộ việc xử lý cho Service
        Borrow savedBorrow = borrowService.createBorrow(dto);

        return ResponseEntity.status(HttpStatus.CREATED).body(savedBorrow);
    }
}