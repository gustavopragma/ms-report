package com.onclass.ms_report.infrastructure.adapter.rest.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BootcampReportWithCapabilitiesAndPersonsResponseDto {
    private String id;
    private Long bootcampId;
    private String name;
    private String description;
    private LocalDate launchDate;
    private Integer duration;
    private Integer capabilityCount;
    private Integer technologyCount;
    private Integer enrolledPersonsCount;
    private List<CapabilityDto> capabilities;
    private List<EnrolledPersonDto> enrolledPersons;
}
