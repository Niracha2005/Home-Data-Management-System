package com.springboot.service;

import com.springboot.model.Category;
import com.springboot.repository.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryService {

    @Autowired
    private CategoryRepository categoryRepository;

    // คืนค่าหมวดหมู่ทั้งหมด
    public List<Category> getAllCategories() {
        return categoryRepository.findAll();
    }

    public Category findById(Integer categoryId) {
        return categoryRepository.findById(categoryId).orElse(null);
    }
}

