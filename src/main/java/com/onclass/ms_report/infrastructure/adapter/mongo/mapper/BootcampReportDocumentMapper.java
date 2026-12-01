package com.onclass.ms_report.infrastructure.adapter.mongo.mapper;

import com.onclass.ms_report.domain.model.BootcampReport;
import com.onclass.ms_report.infrastructure.adapter.mongo.document.BootcampReportDocument;
import org.springframework.stereotype.Component;

@Component
public class BootcampReportDocumentMapper {

    public BootcampReportDocument toDocument(BootcampReport bootcampReport) {
        return new BootcampReportDocument(
            bootcampReport.getId(),
            bootcampReport.getBootcampId(),
            bootcampReport.getName(),
            bootcampReport.getDescription(),
            bootcampReport.getLaunchDate(),
            bootcampReport.getDuration(),
            bootcampReport.getCapabilityCount(),
            bootcampReport.getTechnologyCount(),
            bootcampReport.getEnrolledPersonsCount(),
            bootcampReport.getCapabilities(),
            bootcampReport.getEnrolledPersons()
        );
    }

    public BootcampReport toDomain(BootcampReportDocument bootcampReportDocument) {
        return new BootcampReport(
            bootcampReportDocument.getId(),
            bootcampReportDocument.getBootcampId(),
            bootcampReportDocument.getName(),
            bootcampReportDocument.getDescription(),
            bootcampReportDocument.getLaunchDate(),
            bootcampReportDocument.getDuration(),
            bootcampReportDocument.getCapabilityCount(),
            bootcampReportDocument.getTechnologyCount(),
            bootcampReportDocument.getEnrolledPersonsCount(),
            bootcampReportDocument.getCapabilities(),
            bootcampReportDocument.getEnrolledPersons()
        );
    }
}
