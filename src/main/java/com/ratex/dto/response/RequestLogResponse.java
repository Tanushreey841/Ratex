package com.ratex.dto.response;

import com.ratex.enums.RequestStatus;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RequestLogResponse {

    private Long id;

    private String clientIp;

    private String endpoint;

    private String method;

    private RequestStatus requestStatus;

    private Long responseTime;

    private Integer responseCode;

    private Integer remainingTokens;

    private LocalDateTime requestTime;

}