package com.amr.lab4backend.dto;

import java.time.LocalDateTime;

public record PointResponse(
        Long id,
        Double x,
        Double y,
        Double r,
        boolean hit,
        LocalDateTime attemptTime,
        long executionTime,
        String username
) {}