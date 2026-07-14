package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.Blog;
import com.examly.springapp.service.BlogService;

@RestController
@RequestMapping("api/blogs")
public class BlogController {
    @Autowired
    private BlogService service;
    @PostMapping
    public Blog createBlog(@RequestBody Blog blog)
    {
        return service.createBlog(blog);
    }

    @GetMapping
    public List<Blog> getAllBlogs()
    {
        return service.getAllBlogs();
    }

    @GetMapping("/{id}")
    public Blog getBlogByBlog(@PathVariable Long id)
    {
        return service.getBlogById(id);

    }

    @PutMapping("/{id}")
    public Blog updateBlog(@PathVariable  Long id , @RequestBody Blog blog)
    {
        return service.updateBlog(id, blog);
    }

    // @DeleteMapping("/{id}")
    // public void deleteBlog(@PathVariable Long id)
    // {
    //     service.deleteBlog(id);
    // }


}
