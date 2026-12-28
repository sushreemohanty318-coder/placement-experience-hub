package com.placementhub.backend.service;

import com.placementhub.backend.exception.PostNotFoundException;
import com.placementhub.backend.model.Post;
import com.placementhub.backend.model.PostRequest;
import com.placementhub.backend.repository.PostRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PostService {

    private final PostRepository postRepository;

    public PostService(PostRepository postRepository) {
        this.postRepository = postRepository;
    }

    public Post createPost(PostRequest request) {
        Post post = new Post();
        post.setTitle(request.getTitle());
        post.setContent(request.getContent());
        post.setCompany(request.getCompany());
        post.setRole(request.getRole());
        post.setDifficulty(request.getDifficulty());

        String excerpt = request.getExcerpt();
        if (excerpt == null || excerpt.isBlank()) {
            String content = request.getContent();
            excerpt = content.substring(0, Math.min(150, content.length()));
        }
        post.setExcerpt(excerpt);

        int words = request.getContent().trim().split("\\s+").length;
        post.setReadTime(Math.max(1, (int) Math.ceil(words / 200.0)));
        post.setPublished(true);

        return postRepository.save(post);
    }

    public List<Post> getPosts(String company) {
        if (company == null || company.isBlank()) {
            return postRepository.findAll();
        }
        return postRepository.findByCompanyIgnoreCase(company);
    }

    public Post getPostById(Long id) {
        return postRepository.findById(id)
                .orElseThrow(() -> new PostNotFoundException(id));
    }
}