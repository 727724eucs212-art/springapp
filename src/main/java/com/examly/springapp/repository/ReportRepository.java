package com.examly.springapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.examly.springapp.model.Report;

@Repository
public interface ReportRepository extends JpaRepository<Report, Long>{

}
