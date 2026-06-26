package com.ratex.repository;

import com.ratex.entity.AlgorithmResult;
import com.ratex.entity.Experiment;
import com.ratex.enums.AlgorithmType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface AlgorithmResultRepository extends JpaRepository<AlgorithmResult, Long> {

    List<AlgorithmResult> findByAlgorithmType(AlgorithmType algorithmType);

    List<AlgorithmResult> findByExperiment(Experiment experiment);

    List<AlgorithmResult> findByExperimentId(Long experimentId);

    Optional<AlgorithmResult> findTopByAlgorithmTypeOrderByThroughputDesc(
            AlgorithmType algorithmType);

    Optional<AlgorithmResult> findTopByAlgorithmTypeOrderByAverageLatencyAsc(
            AlgorithmType algorithmType);

}