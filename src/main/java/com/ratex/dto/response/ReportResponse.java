package com.ratex.dto.response;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ReportResponse {

    private Long Id;

    private String reportName;

    private String reportType;

    private String filePath;

    private String fileFormat;

    private Long fileSize;

    private LocalDateTime generatedAt;

}