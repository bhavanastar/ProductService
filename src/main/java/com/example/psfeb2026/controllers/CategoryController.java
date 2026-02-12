package com.example.psfeb2026.controllers;

import com.example.psfeb2026.models.Category;
import lombok.Getter;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/categories")
public class CategoryController {
    @GetMapping("/{categoryId}")
    public Category getCategoryId(@PathVariable("categoryId") Long categoryId) {
        throw new RuntimeException();
    }
}
