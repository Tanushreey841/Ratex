package com.ratex.service;

import com.ratex.dto.request.SimulationRequest;
import com.ratex.dto.response.SimulationResponse;

import java.util.List;

public interface SimulationService {

    SimulationResponse startSimulation(SimulationRequest request);

    SimulationResponse stopSimulation(Long simulationId);

    SimulationResponse getSimulation(Long simulationId);

    List<SimulationResponse> getAllSimulations();

    void deleteSimulation(Long simulationId);

}