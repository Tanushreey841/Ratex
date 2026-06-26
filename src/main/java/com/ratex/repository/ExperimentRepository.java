package com.ratex.repository;

import com.ratex.entity.Experiment;
import com.ratex.entity.Simulation;
import com.ratex.entity.User;
import com.ratex.enums.AlgorithmType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ExperimentRepository extends JpaRepository<Experiment, Long> {

    List<Experiment> findByUser(User user);

    List<Experiment> findBySimulation(Simulation simulation);

    List<Experiment> findBySimulationId(Long simulationId);

    List<Experiment> findByAlgorithmType(AlgorithmType algorithmType);

    List<Experiment> findByExperimentNameContainingIgnoreCase(String keyword);

}