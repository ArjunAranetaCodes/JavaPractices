package com.blog.controller;

import com.blog.model.BlogPost;
import com.blog.service.BlogPostService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/posts")
@CrossOrigin(origins = "http://localhost:4200")
public class BlogPostController {

    @Autowired
    private BlogPostService blogPostService;

    @GetMapping
    public ResponseEntity<List<BlogPost>> getAllPosts() {
        List<BlogPost> posts = blogPostService.getAllPosts();
        return ResponseEntity.ok(posts);
    }

    @GetMapping("/{id}")
    public ResponseEntity<BlogPost> getPostById(@PathVariable Long id) {
        BlogPost post = blogPostService.getPostById(id);
        if (post != null) {
            return ResponseEntity.ok(post);
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/search")
    public ResponseEntity<List<BlogPost>> searchPosts(@RequestParam String query) {
        List<BlogPost> posts = blogPostService.searchPosts(query);
        return ResponseEntity.ok(posts);
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<List<BlogPost>> getPostsByStatus(@PathVariable String status) {
        try {
            BlogPost.Status postStatus = BlogPost.Status.valueOf(status.toUpperCase());
            List<BlogPost> posts = blogPostService.getPostsByStatus(postStatus);
            return ResponseEntity.ok(posts);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @GetMapping("/category/{category}")
    public ResponseEntity<List<BlogPost>> getPostsByCategory(@PathVariable String category) {
        try {
            BlogPost.Category postCategory = BlogPost.Category.valueOf(category.toUpperCase());
            List<BlogPost> posts = blogPostService.getPostsByCategory(postCategory);
            return ResponseEntity.ok(posts);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @GetMapping("/author/{author}")
    public ResponseEntity<List<BlogPost>> getPostsByAuthor(@PathVariable String author) {
        List<BlogPost> posts = blogPostService.getPostsByAuthor(author);
        return ResponseEntity.ok(posts);
    }

    @GetMapping("/featured")
    public ResponseEntity<List<BlogPost>> getFeaturedPosts() {
        List<BlogPost> posts = blogPostService.getFeaturedPosts();
        return ResponseEntity.ok(posts);
    }

    @PostMapping
    public ResponseEntity<BlogPost> createPost(@RequestBody BlogPost post) {
        BlogPost created = blogPostService.createPost(post);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<BlogPost> updatePost(@PathVariable Long id, @RequestBody BlogPost post) {
        BlogPost updated = blogPostService.updatePost(id, post);
        if (updated != null) {
            return ResponseEntity.ok(updated);
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePost(@PathVariable Long id) {
        boolean deleted = blogPostService.deletePost(id);
        if (deleted) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}


