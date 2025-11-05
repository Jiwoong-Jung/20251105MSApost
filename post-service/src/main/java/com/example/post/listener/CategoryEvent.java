package com.example.post.listener;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

// Category Service에서 발행하는 이벤트와 동일한 구조여야 함
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CategoryEvent {
    private Long id;
    private String name;
    private String description;
    private String operation; // "CREATE", "UPDATE", "DELETE"
}