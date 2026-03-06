package com.example.spring_session8.service.impl;

import com.example.spring_session8.models.dto.BorrowCreateDTO;
import com.example.spring_session8.models.entity.Borrow;
import com.example.spring_session8.repository.BorrowRepository;
import com.example.spring_session8.service.BorrowService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class BorrowServiceImpl implements BorrowService {

    @Autowired
    private BorrowRepository borrowRepository;

    @Override
    public Borrow createBorrow(BorrowCreateDTO dto) {
        Borrow borrow = new Borrow();
        borrow.setUsername(dto.getUsername());
        borrow.setBookId(dto.getBookId());

        return borrowRepository.save(borrow);
    }
}