package com.ratex.dto.response;

import com.ratex.enums.AlertLevel;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AlertResponse {

    private Long id;

    private AlertLevel level;

    private String title;

    private String message;

    private boolean resolved;

    private String createdBy;

    private LocalDateTime createdAt;

    private LocalDateTime resolvedAt;

}