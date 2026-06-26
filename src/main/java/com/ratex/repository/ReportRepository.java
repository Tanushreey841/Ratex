package com.ratex.repository;

import com.ratex.entity.Experiment;
import com.ratex.entity.Report;
import com.ratex.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ReportRepository extends JpaRepository<Report, Long> {

    List<Report> findByGeneratedBy(User generatedBy);

    List<Report> findByExperiment(Experiment experiment);

    List<Report> findByReportType(String reportType);

    List<Report> findByReportNameContainingIgnoreCase(String keyword);

}