package com.example.validator;

import com.example.model.BorrowRequest;
import jakarta.validation.Constraint;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import jakarta.validation.Payload;

import java.lang.annotation.*;

@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = ReturnDateValidator.Validator.class)
@Documented
public @interface ReturnDateValidator {

    String message() default "Ngày trả phải sau ngày nhận";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};

    class Validator implements ConstraintValidator<ReturnDateValidator, BorrowRequest> {

        @Override
        public boolean isValid(BorrowRequest request,
                               ConstraintValidatorContext context) {

            if (request.getBorrowDate() == null ||
                    request.getReturnDate() == null) {
                return true;
            }

            boolean valid = request.getReturnDate()
                    .isAfter(request.getBorrowDate());

            if (!valid) {

                context.disableDefaultConstraintViolation();

                context.buildConstraintViolationWithTemplate(
                                "Ngày trả phải sau ngày nhận"
                        )
                        .addPropertyNode("returnDate")
                        .addConstraintViolation();
            }

            return valid;
        }
    }
}