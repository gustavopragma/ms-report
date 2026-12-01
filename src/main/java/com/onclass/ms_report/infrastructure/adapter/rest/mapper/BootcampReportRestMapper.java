package com.onclass.ms_report.infrastructure.adapter.rest.mapper;

import com.onclass.ms_report.domain.model.BootcampReport;
import com.onclass.ms_report.domain.model.CapabilityReport;
import com.onclass.ms_report.domain.model.EnrolledPerson;
import com.onclass.ms_report.domain.model.TechnologyReport;
import com.onclass.ms_report.infrastructure.adapter.rest.dto.*;
import org.springframework.stereotype.Component;

@Component
public class BootcampReportRestMapper {

    public BootcampReport toDomain(
        RegisterBootcampReportRequestDto registerBootcampReportRequestDto
    ) {
        return new BootcampReport(
            null,
            registerBootcampReportRequestDto.getBootcampId(),
            registerBootcampReportRequestDto.getName(),
            registerBootcampReportRequestDto.getDescription(),
            registerBootcampReportRequestDto.getLaunchDate(),
            registerBootcampReportRequestDto.getDuration(),
            null,
            null,
            null,
            registerBootcampReportRequestDto.getCapabilities().stream()
                .map(this::toCapabilityReport)
                .toList(),
            null
        );
    }

    public CapabilityReport toCapabilityReport(CapabilityDto capabilityDto) {
        return new CapabilityReport(
            capabilityDto.getId(),
            capabilityDto.getName(),
            capabilityDto.getTechnologies().stream()
                .map(this::toTechnologyReport)
                .toList()
        );
    }

    public CapabilityDto toCapabilityDto(CapabilityReport capabilityReport) {
        return new CapabilityDto(
            capabilityReport.getId(),
            capabilityReport.getName(),
            capabilityReport.getTechnologies().stream()
                .map(this::toTechnologyDto)
                .toList()
        );
    }

    public TechnologyReport toTechnologyReport(TechnologyDto technologyDto) {
        return new TechnologyReport(
            technologyDto.getId(),
            technologyDto.getName()
        );
    }

    public TechnologyDto toTechnologyDto(TechnologyReport technologyReport) {
        return new TechnologyDto(
            technologyReport.getId(),
            technologyReport.getName()
        );
    }

    public BootcampReportResponseDto toResponseDto(BootcampReport bootcampReport) {
        return new BootcampReportResponseDto(
            bootcampReport.getId(),
            bootcampReport.getBootcampId(),
            bootcampReport.getName(),
            bootcampReport.getDescription(),
            bootcampReport.getLaunchDate(),
            bootcampReport.getDuration(),
            bootcampReport.getCapabilityCount(),
            bootcampReport.getTechnologyCount(),
            bootcampReport.getEnrolledPersonsCount()
        );
    }

    public BootcampReportWithCapabilitiesAndPersonsResponseDto toResponseWithCapabilitiesAndPersonsDto(
        BootcampReport bootcampReport
    ) {
        return new BootcampReportWithCapabilitiesAndPersonsResponseDto(
            bootcampReport.getId(),
            bootcampReport.getBootcampId(),
            bootcampReport.getName(),
            bootcampReport.getDescription(),
            bootcampReport.getLaunchDate(),
            bootcampReport.getDuration(),
            bootcampReport.getCapabilityCount(),
            bootcampReport.getTechnologyCount(),
            bootcampReport.getEnrolledPersonsCount(),
            bootcampReport.getCapabilities().stream()
                .map(this::toCapabilityDto)
                .toList(),
            bootcampReport.getEnrolledPersons().stream()
                .map(this::toEnrolledPersonDto)
                .toList()
        );
    }

    public EnrolledPersonDto toEnrolledPersonDto(EnrolledPerson enrolledPerson) {
        return new EnrolledPersonDto(
            enrolledPerson.getName(),
            enrolledPerson.getEmail()
        );
    }
}
