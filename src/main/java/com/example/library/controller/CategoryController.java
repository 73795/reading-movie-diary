package com.example.library.controller;

import com.example.library.Category;
import com.example.library.repository.CategoryRepository;
import io.micronaut.http.HttpResponse;
import io.micronaut.http.HttpStatus;
import io.micronaut.http.annotation.*;

@Controller("/categories")
public class CategoryController {

    private final CategoryRepository categoryRepository;

    public CategoryController(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    @Get
    public Iterable<Category> getAllCategories() {
        return categoryRepository.findAll();
    }

    @Post
    public HttpResponse<Category> createCategory(@Body Category category) {
        if (category.getName() == null || category.getName().isBlank()) {
            return HttpResponse.badRequest();
        }
        if (categoryRepository.existsByName(category.getName())) {
            return HttpResponse.status(HttpStatus.CONFLICT);
        }
        return HttpResponse.created(categoryRepository.save(category));
    }
}