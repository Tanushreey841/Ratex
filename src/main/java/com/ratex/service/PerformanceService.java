package com.ratex.service;

import com.ratex.dto.response.PerformanceResponse;

import java.util.List;

public interface PerformanceService {

    PerformanceResponse getCurrentPerformance();

    List<PerformanceResponse> compareAlgorithms();

}