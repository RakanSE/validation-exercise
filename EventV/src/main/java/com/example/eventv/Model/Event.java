package com.example.eventv.Model;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDate;

@Data
@AllArgsConstructor
public class Event {

    @NotNull(message = "ID cannot be empty")
    @Min(value = 100, message = "ID length should be more than 2")
    private int id;

    @NotEmpty(message = "Description cannot be empty")
    @Size(min = 16, message = "Description length should be more than 15")
    private String description;

    @NotNull(message = "Capacity cannot be empty")
    @Min(value = 26, message = "Capacity should be more than 25")
    private int capacity;

    @NotNull(message = "Start date cannot be empty")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate startDate;

    @NotNull(message = "End date cannot be empty")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate endDate;
}