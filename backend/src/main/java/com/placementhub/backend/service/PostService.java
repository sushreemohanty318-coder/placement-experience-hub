package com.placementhub.backend.service;

import com.placementhub.backend.model.Post;
import com.placementhub.backend.repository.PostRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PostService {

    private final PostRepository postRepository;

    public PostService(PostRepository postRepository) {
        this.postRepository = postRepository;
    }

    public Post createPost(Post post) {
        if (post.getExcerpt() == null || post.getExcerpt().isBlank()) {
            String content = post.getContent();
            post.setExcerpt(content.substring(0, Math.min(150, content.length())));
        }
        int words = post.getContent().trim().split("\\s+").length;
        post.setReadTime(Math.max(1, (int) Math.ceil(words / 200.0)));
        post.setPublished(true);
        return postRepository.save(post);
    }

    public List<Post> getAllPosts() {
        return postRepository.findAll();
    }
}