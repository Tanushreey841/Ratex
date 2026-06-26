package com.ratex.repository;

import com.ratex.entity.SystemMetric;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SystemMetricRepository extends JpaRepository<SystemMetric, Long> {

    List<SystemMetric> findTop100ByOrderByRecordedAtDesc();

    SystemMetric findTopByOrderByRecordedAtDesc();

}