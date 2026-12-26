package com.placementhub.backend.controller;

import com.placementhub.backend.model.Post;
import com.placementhub.backend.service.PostService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/posts")
public class PostController {

    private final PostService postService;

    public PostController(PostService postService) {
        this.postService = postService;
    }

    @PostMapping
    public ResponseEntity<Post> create(@RequestBody Post post) {
        return ResponseEntity.status(201).body(postService.createPost(post));
    }

    @GetMapping
    public List<Post> getAll() {
        return postService.getAllPosts();
    }
}