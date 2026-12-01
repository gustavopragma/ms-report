package com.onclass.ms_report.infrastructure.adapter.rest.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RegisterBootcampReportRequestDto {

    @NotNull(message = "bootcampId is required")
    private Long bootcampId;

    @NotBlank(message = "name is required")
    private String name;

    @NotBlank(message = "description is required")
    private String description;

    @NotNull(message = "launchDate is required")
    private LocalDate launchDate;

    @NotNull(message = "duration is required")
    private Integer duration;

    @NotEmpty(message = "capabilities are required")
    private List<CapabilityDto> capabilities;
}
