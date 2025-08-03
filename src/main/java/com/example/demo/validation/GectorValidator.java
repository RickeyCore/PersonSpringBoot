package com.example.demo.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class GectorValidator implements ConstraintValidator<MinLength, String> {
    @Override
    public boolean isValid(String s, ConstraintValidatorContext context) {
        return s.length() >= 3;
    }
}
