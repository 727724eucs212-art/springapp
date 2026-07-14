package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Blog;
import com.examly.springapp.model.Report;
import com.examly.springapp.repository.ReportRepository;

@Service
public class ReportService {
    @Autowired
    private ReportRepository repo;

    public Report submitReport(Report report)
    {
        return repo.save(report);
    }
    public List<Report> getAllReports()
    {
        return repo.findAll();
    }
    public Blog createBlog(Blog blog) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'createBlog'");
    }

}
