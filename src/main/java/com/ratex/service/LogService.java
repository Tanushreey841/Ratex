package com.ratex.service;

import com.ratex.dto.response.RequestLogResponse;

import java.util.List;

public interface LogService {

    List<RequestLogResponse> getAllLogs();

    RequestLogResponse getLogById(Long logId);

    List<RequestLogResponse> getLogsByUser(Long userId);

    void clearLogs();

}