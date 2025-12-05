package com.amr.lab4backend.dto;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class PointResponse {
    private Long id;
    private Double x;
    private Double y;
    private Double r;
    private boolean isHit;
    private LocalDateTime attemptTime;
    private long executionTime;
    private String username;
}