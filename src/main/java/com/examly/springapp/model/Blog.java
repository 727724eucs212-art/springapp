package com.examly.springapp.model;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Blog {
    @Id
    private Long id;
    private String title;
    private String contents;
    private List<String> tags;
    public Blog()
    {
        
    }
    public Blog(Long id, String title, String contents, List<String> tags) {
        this.id = id;
        this.title = title;
        this.contents = contents;
        this.tags = tags;
    }
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public String getTitle() {
        return title;
    }
    public void setTitle(String title) {
        this.title = title;
    }
    public String getContents() {
        return contents;
    }
    public void setContents(String contents) {
        this.contents = contents;
    }
    public List<String> getTags() {
        return tags;
    }
    public void setTags(List<String> tags) {
        this.tags = tags;
    }

}
