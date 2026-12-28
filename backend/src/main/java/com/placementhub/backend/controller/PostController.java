package com.placementhub.backend.controller;

import com.placementhub.backend.model.Post;
import com.placementhub.backend.model.PostRequest;
import com.placementhub.backend.service.PostService;
import jakarta.validation.Valid;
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
    public ResponseEntity<Post> create(@Valid @RequestBody PostRequest request) {
        return ResponseEntity.status(201).body(postService.createPost(request));
    }

    @GetMapping
    public List<Post> getAll(@RequestParam(required = false) String company) {
        return postService.getPosts(company);
    }

    @GetMapping("/{id}")
    public Post getById(@PathVariable Long id) {
        return postService.getPostById(id);
    }
}