package com.onclass.ms_report.infrastructure.adapter.rest.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BootcampReportResponseDto {
    private String id;
    private Long bootcampId;
    private String name;
    private String description;
    private LocalDate launchDate;
    private Integer duration;
    private Integer capabilityCount;
    private Integer technologyCount;
    private Integer enrolledPersonsCount;
}
