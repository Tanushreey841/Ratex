package com.ratex.repository;

import com.ratex.entity.Simulation;
import com.ratex.entity.TrafficRecord;
import com.ratex.enums.TrafficType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface TrafficRecordRepository extends JpaRepository<TrafficRecord, Long> {

    /**
     * Get all traffic records for a simulation.
     */
    List<TrafficRecord> findBySimulation(Simulation simulation);

    /**
     * Get all traffic records using simulation id.
     */
    List<TrafficRecord> findBySimulationId(Long simulationId);

    /**
     * Get traffic records by traffic type.
     */
    List<TrafficRecord> findByTrafficType(TrafficType trafficType);

    /**
     * Get traffic records between a time range.
     */
    List<TrafficRecord> findByRecordedAtBetween(
            LocalDateTime startTime,
            LocalDateTime endTime
    );

    /**
     * Latest 100 traffic records.
     */
    List<TrafficRecord> findTop100ByOrderByRecordedAtDesc();

    /**
     * Latest traffic record.
     */
    TrafficRecord findTopByOrderByRecordedAtDesc();

}