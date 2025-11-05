package com.example.post.repository;

import com.example.post.model.Post;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface PostRepository extends JpaRepository<Post, Long> {
    // 목록 조회 시 CategoryMirror 정보를 Fetch Join
    @Query("SELECT p FROM Post p JOIN FETCH p.category")
    List<Post> findAllWithCategory();

    // 특정 게시글 조회 시 CategoryMirror 정보를 Fetch Join
    @Query("SELECT p FROM Post p JOIN FETCH p.category WHERE p.id = :id")
    Optional<Post> findByIdWithCategory(@Param("id") Long id);
}
