package com.example.product.controller;

import com.example.product.model.Category;
import com.example.product.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/categorys")
public class CategoryController {

    @Autowired
    private CategoryService categoryService;

    // 모든 카테고리 조회 (게시글 서비스의 복제 테이블 초기화 용도 등으로 사용)
    @GetMapping
    public List<Category> getAllCategories() {
        return categoryService.findAllCategories();
    }

    // 단일 카테고리 조회
    @GetMapping("/{id}")
    public ResponseEntity<Category> getCategoryById(@PathVariable Long id) {
        return categoryService.findCategoryById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // 카테고리 생성 (이벤트 발행 포함)
    @PostMapping
    public Category createCategory(@RequestBody Category category) {
        return categoryService.saveOrUpdateCategory(category);
    }

    // 카테고리 수정 (이벤트 발행 포함)
    @PutMapping("/{id}")
    public ResponseEntity<Category> updateCategory(@PathVariable Long id, @RequestBody Category categoryDetails) {
        Optional<Category> existingCategory = categoryService.findCategoryById(id);
        if (existingCategory.isPresent()) {
            categoryDetails.setId(id);
            return ResponseEntity.ok(categoryService.saveOrUpdateCategory(categoryDetails));
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    // 카테고리 삭제 (이벤트 발행 포함)
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCategory(@PathVariable Long id) {
        if (categoryService.findCategoryById(id).isPresent()) {
            categoryService.deleteCategory(id);
            return ResponseEntity.ok().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}