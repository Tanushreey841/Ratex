package com.ratex.repository;

import com.ratex.entity.Alert;
import com.ratex.entity.User;
import com.ratex.enums.AlertLevel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AlertRepository extends JpaRepository<Alert, Long> {

    List<Alert> findByResolvedFalse();

    List<Alert> findByResolvedTrue();

    List<Alert> findByLevel(AlertLevel level);

    List<Alert> findByUser(User user);

    List<Alert> findByUserAndResolvedFalse(User user);

}