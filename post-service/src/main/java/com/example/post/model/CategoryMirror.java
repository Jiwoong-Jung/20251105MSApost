package com.example.post.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Entity
@Table(name = "CATEGORY_MIRROR")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CategoryMirror {

    @Id // 원본 Category ID와 동일
    private Long id;

    private String name; // 이름만 복제
}
