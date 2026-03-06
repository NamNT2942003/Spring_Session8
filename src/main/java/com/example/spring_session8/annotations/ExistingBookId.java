package com.example.spring_session8.annotations;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import java.lang.annotation.*;

@Documented
@Constraint(validatedBy = BookIdValidator.class) // Trỏ tới lớp xử lý logic
@Target({ElementType.FIELD}) // Chỉ áp dụng cho các thuộc tính (field)
@Retention(RetentionPolicy.RUNTIME)
public @interface ExistingBookId {

    // Message mặc định trả về nếu validation thất bại
    String message() default "Sách không tồn tại trong hệ thống";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}