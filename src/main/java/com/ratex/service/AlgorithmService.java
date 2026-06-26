package com.ratex.service;

import com.ratex.dto.request.AlgorithmRequest;
import com.ratex.dto.response.AlgorithmResponse;

import java.util.List;

public interface AlgorithmService {

    AlgorithmResponse getCurrentAlgorithm();

    List<AlgorithmResponse> getAllAlgorithms();

    AlgorithmResponse switchAlgorithm(AlgorithmRequest request);

}