package com.example.demo.model;

import com.example.demo.validation.MinLength;

public record PersonRequest(Long id, @MinLength String name, Integer age, String email) {
}
