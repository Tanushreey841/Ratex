package com.ratex.service;

import com.ratex.dto.request.ExperimentRequest;
import com.ratex.dto.response.ExperimentResponse;

import java.util.List;

public interface ResearchService {

    ExperimentResponse startExperiment(ExperimentRequest request);

    ExperimentResponse stopExperiment(Long experimentId);

    ExperimentResponse getExperiment(Long experimentId);

    List<ExperimentResponse> getAllExperiments();

    void deleteExperiment(Long experimentId);

}