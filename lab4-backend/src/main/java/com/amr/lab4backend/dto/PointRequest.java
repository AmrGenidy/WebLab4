package com.amr.lab4backend.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class PointRequest {

    @NotNull(message = "X must be set")
    @Min(value = -5, message = "X must be >= -5")
    @Max(value = 5, message = "X must be <= 5")
    private Double x;

    @NotNull(message = "Y must be set")
    @Min(value = -3, message = "Y must be >= -3")
    @Max(value = 5, message = "Y must be <= 5")
    private Double y;

    @NotNull(message = "R must be set")
    @Min(value = 0, message = "R must be positive")
    @Max(value = 5, message = "R must be <= 5")
    private Double r;
}