package com.ratex.service;

import com.ratex.dto.request.AlertRequest;
import com.ratex.dto.response.AlertResponse;

import java.util.List;

public interface AlertService {

    AlertResponse createAlert(AlertRequest request);

    AlertResponse resolveAlert(Long alertId);

    AlertResponse getAlertById(Long alertId);

    List<AlertResponse> getAllAlerts();

}