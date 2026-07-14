package com.examly.springapp.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Report {
    @Id
    private Long id;
    private String conentType;
    private String contentId;
    public Report(Long id, String conentType, String contentId) {
        this.id = id;
        this.conentType = conentType;
        this.contentId = contentId;
    }
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public String getConentType() {
        return conentType;
    }
    public void setConentType(String conentType) {
        this.conentType = conentType;
    }
    public String getContentId() {
        return contentId;
    }
    public void setContentId(String contentId) {
        this.contentId = contentId;
    }
    public Report()
    {

    }
}
