package com.example.post.controller;

import com.example.post.model.CategoryMirror;
import com.example.post.model.Post;
import com.example.post.model.PostRequest;
import com.example.post.model.PostResponse;
import com.example.post.repository.CategoryMirrorRepository;
import com.example.post.service.PostService;
import org.apache.http.protocol.HTTP;
import org.aspectj.weaver.ast.Not;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/posts")
@CrossOrigin(origins = "*") // CORS 허용
public class PostController {

    private final PostService postService;
    private final CategoryMirrorRepository categoryMirrorRepository; // 로컬 CategoryMirror 조회용

    public PostController(PostService postService, CategoryMirrorRepository categoryMirrorRepository) {
        this.postService = postService;
        this.categoryMirrorRepository = categoryMirrorRepository;
    }

    // 유효한 CategoryMirror 객체를 조회하고 없으면 null을 반환하는 헬퍼 메서드
    private CategoryMirror getValidCategoryMirror(Long categoryId) {
        if (categoryId == null) return null;
        return categoryMirrorRepository.findById(categoryId).orElse(null);
    }

    // 전체 조회 (Fetch Join으로 카테고리 정보 포함)
//    @GetMapping
//    public List<Post> getAllPosts() {
//        return postService.getAllPosts();
//    }
    @GetMapping
    public List<PostResponse> getAllPosts() {
        return postService.getAllPosts()
                .stream()
                .map(PostResponse::fromEntity)
                .toList();
    }

    // 단건 조회 (Fetch Join으로 카테고리 정보 포함)
    @GetMapping("/{id}")
    public ResponseEntity<Post> getPost(@PathVariable Long id) {
        try {
            Post post = postService.getPostById(id);
            return ResponseEntity.ok(post);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // 등록 (PostRequest DTO 사용)
    @PostMapping
    public ResponseEntity<Post> createPost(@RequestBody PostRequest request) {
        CategoryMirror categoryMirror = getValidCategoryMirror(request.getCategoryId());

        if (categoryMirror == null) {
            System.out.println("-------------->"+request.getCategoryId());
            // 카테고리 ID가 유효하지 않으면 400 Bad Request
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(null);
        }

        // DTO와 CategoryMirror를 사용하여 Post 엔티티 생성
        Post newPost = request.toEntity(categoryMirror);

        Post createdPost = postService.createPost(newPost);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdPost);
    }

    // 수정 (PostRequest DTO 사용)
    @PutMapping("/{id}")
    public ResponseEntity<Post> updatePost(@PathVariable Long id, @RequestBody PostRequest request) {
        CategoryMirror categoryMirror = getValidCategoryMirror(request.getCategoryId());

        if (categoryMirror == null) {
            // 카테고리 ID가 유효하지 않으면 400 Bad Request
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(null);
        }

        // DTO와 CategoryMirror를 사용하여 업데이트에 필요한 Post 객체 생성
        Post updatedPostDetails = request.toEntity(categoryMirror);

        try {
            // Service를 통해 업데이트 (category도 함께 업데이트됨)
            Post updatedPost = postService.updatePost(id, updatedPostDetails);
            return ResponseEntity.ok(updatedPost);
        } catch (RuntimeException e) {
            // 게시글 ID를 찾을 수 없는 경우
            return ResponseEntity.notFound().build();
        }
    }

    // 삭제
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT) // 성공적으로 삭제되면 204 No Content 반환
    public void deletePost(@PathVariable Long id) {
        // 서비스에서 게시글이 없는 경우 예외를 처리하도록 위임
        postService.deletePost(id);
    }
}
