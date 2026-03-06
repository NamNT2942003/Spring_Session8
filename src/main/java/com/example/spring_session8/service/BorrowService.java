package com.example.spring_session8.service;

import com.example.spring_session8.models.dto.BorrowCreateDTO;
import com.example.spring_session8.models.entity.Borrow;

public interface BorrowService {
    Borrow createBorrow(BorrowCreateDTO dto);
}