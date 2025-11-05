package com.example.post.repository;

import com.example.post.model.CategoryMirror;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryMirrorRepository extends JpaRepository<CategoryMirror, Long> {
}