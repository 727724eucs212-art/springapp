package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Blog;
import com.examly.springapp.model.Comment;
import com.examly.springapp.repository.BlogRepository;
import com.examly.springapp.repository.CommentRepository;

import jakarta.persistence.Id;

@Service
public class CommentService {
    @Autowired
    private CommentRepository repo;

    @Autowired
    private BlogRepository repo1;

    public Comment addComment(Long blogId, Comment comment)
    {
        Blog blog = repo1.findById(blogId).orElse(null);

        if (blog != null) {
            comment.setBlog(blog);
            return repo.save(comment);
        }
        return null;
    }

    public List<Comment> getCommentsByBlogId(Long blogId){
        return repo.findByBlogId(blogId);
    }

    public void deleteComment(Long id){
        repo.deleteById(id);
    }

}
