package com.ratex.service;

import com.ratex.dto.response.MetricsResponse;
import com.ratex.dto.response.SystemHealthResponse;

import java.util.List;

public interface MetricsService {

    /**
     * Returns latest system metrics.
     *
     * @return latest metrics
     */
    MetricsResponse getCurrentMetrics();

    /**
     * Returns complete system health.
     *
     * @return system health
     */
    SystemHealthResponse getSystemHealth();

    /**
     * Returns historical metrics.
     *
     * @return metrics history
     */
    List<MetricsResponse> getMetricsHistory();

}