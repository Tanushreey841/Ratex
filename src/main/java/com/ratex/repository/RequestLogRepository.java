package com.ratex.repository;

import com.ratex.entity.RequestLog;
import com.ratex.entity.User;
import com.ratex.enums.AlgorithmType;
import com.ratex.enums.RequestStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface RequestLogRepository extends JpaRepository<RequestLog, Long> {

    List<RequestLog> findByUser(User user);

    List<RequestLog> findByAlgorithmType(AlgorithmType algorithmType);

    List<RequestLog> findByRequestStatus(RequestStatus requestStatus);

    List<RequestLog> findByRequestTimeBetween(
            LocalDateTime start,
            LocalDateTime end);

    List<RequestLog> findTop100ByOrderByRequestTimeDesc();

}