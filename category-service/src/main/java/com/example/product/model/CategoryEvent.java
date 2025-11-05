package com.example.product.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CategoryEvent {
    private Long id;
    private String name;
    private String description;
    private String operation; // "CREATE", "UPDATE", "DELETE"
}
