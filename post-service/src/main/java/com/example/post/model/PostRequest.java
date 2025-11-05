package com.example.post.model;

import com.example.post.model.CategoryMirror;
import com.example.post.model.Post;
import lombok.Data;

@Data
public class PostRequest {
    private String title;
    private String content;
    private String author;
    private Long categoryId; // 카테고리 ID만 받음

    public Post toEntity(CategoryMirror categoryMirror) {
        return Post.builder()
                .title(this.title)
                .content(this.content)
                .author(this.author)
                .category(categoryMirror) // CategoryMirror 객체 설정
                .build();
    }
}
