package com.ratex.service;

import com.ratex.dto.response.DashboardResponse;

public interface DashboardService {

    /**
     * Returns complete dashboard information.
     *
     * @return dashboard response
     */
    DashboardResponse getDashboardData();

}