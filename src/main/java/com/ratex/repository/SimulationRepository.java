package com.ratex.repository;

import com.ratex.entity.Simulation;
import com.ratex.entity.User;
import com.ratex.enums.AlgorithmType;
import com.ratex.enums.SimulationStatus;
import com.ratex.enums.TrafficType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SimulationRepository extends JpaRepository<Simulation, Long> {

    List<Simulation> findByUser(User user);

    List<Simulation> findByStatus(SimulationStatus status);

    List<Simulation> findByTrafficType(TrafficType trafficType);

    List<Simulation> findByAlgorithmType(AlgorithmType algorithmType);

    List<Simulation> findBySimulationNameContainingIgnoreCase(String keyword);

}