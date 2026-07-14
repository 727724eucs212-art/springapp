package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Blog;
import com.examly.springapp.repository.BlogRepository;

@Service
public class BlogService {
    @Autowired
    private BlogRepository repo;

    public Blog createBlog(Blog blog)
    {
        return repo.save(blog);
    }

    public List<Blog> getAllBlogs()
    {
        return repo.findAll();
    }
    public Blog getBlogById(Long id)
    {
        return repo.findById(id).orElse(null);
    }
    public Blog updateBlog(Long id, Blog blog){
        Blog oldBlog = repo.findById(id).orElse(null);

        if (oldBlog != null){
            oldBlog.setTitle(blog.getTitle());
            oldBlog.setContents(blog.getContent());
            oldBlog.setTags(blog.getTags());
            return repo.save(oldBlog);
        }
        return null;
    }
    public void deleteBlog(Long id)
    {
        repo.deleteById(id);
    }

}
