package com.example.spring_session8.annotations;


import com.example.spring_session8.repository.BookRepository;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import org.springframework.beans.factory.annotation.Autowired;

public class BookIdValidator implements ConstraintValidator<ExistingBookId, Long> {

    // Inject Repository thoải mái vì Spring quản lý class này
    @Autowired
    private BookRepository bookRepository;

    @Override
    public boolean isValid(Long bookId, ConstraintValidatorContext context) {
        // Bỏ qua nếu bookId null (để @NotNull lo việc này)
        if (bookId == null) {
            return true;
        }

        // Kiểm tra xem ID có tồn tại trong Database không
        return bookRepository.existsById(bookId);
    }
}