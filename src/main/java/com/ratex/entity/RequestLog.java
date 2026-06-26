package com.ratex.entity;

import com.ratex.entity.base.BaseEntity;
import com.ratex.enums.AlgorithmType;
import com.ratex.enums.RequestStatus;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "request_logs")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RequestLog extends BaseEntity {



    @Column(nullable = false)
    private String clientIp;

    @Column(nullable = false)
    private String endpoint;

    @Column(nullable = false)
    private String httpMethod;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private AlgorithmType algorithmType;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private RequestStatus requestStatus;

    @Column(nullable = false)
    private Long responseTime;

    @Column(nullable = false)
    private Integer responseCode;

    @Column(nullable = false)
    private Long requestSize;

    @Column(nullable = false)
    private Long responseSize;

    @Column(nullable = false)
    private Integer remainingTokens;

    @Column(nullable = false)
    private LocalDateTime requestTime;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private User user;

    @PrePersist
    public void onCreate() {
        requestTime = LocalDateTime.now();
    }
}