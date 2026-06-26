package com.ratex.service;

import com.ratex.dto.response.AlgorithmResponse;
import com.ratex.dto.response.SystemHealthResponse;

public interface AdaptiveService {

    SystemHealthResponse evaluateSystemHealth();

    AlgorithmResponse determineOptimalAlgorithm();

    int calculateDynamicRateLimit();

    void updateAdaptiveConfiguration();

}