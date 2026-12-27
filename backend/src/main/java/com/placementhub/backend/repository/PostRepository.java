package com.placementhub.backend.repository;

import com.placementhub.backend.model.Post;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PostRepository extends JpaRepository<Post, Long> {

    List<Post> findByCompanyIgnoreCase(String company);
}