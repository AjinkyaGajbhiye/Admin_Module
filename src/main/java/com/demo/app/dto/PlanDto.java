package com.demo.app.dto;

import java.time.LocalDate;

import javax.validation.constraints.Future;
import javax.validation.constraints.FutureOrPresent;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

import lombok.Data;

@Data
public class PlanDto {

    private int id;

    @NotBlank(message = "Plan name is mandatory")
    private String planName;

    @NotBlank(message = "Plan description is mandatory")
    private String description;

    @NotNull(message = "Plan active status is mandatory")
    private Boolean active;

    @NotNull(message = "Start date is mandatory")
    @FutureOrPresent(message = "Start date must be today or future")
    private LocalDate startDate;

    @NotNull(message = "End date is mandatory")
    @Future(message = "End date must be in the future")
    private LocalDate endDate;
}
