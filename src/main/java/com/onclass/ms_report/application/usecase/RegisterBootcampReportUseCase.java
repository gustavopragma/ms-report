package com.onclass.ms_report.application.usecase;

import com.onclass.ms_report.domain.model.BootcampReport;
import com.onclass.ms_report.domain.model.CapabilityReport;
import com.onclass.ms_report.domain.model.TechnologyReport;
import com.onclass.ms_report.domain.repository.BootcampReportRepository;
import reactor.core.publisher.Mono;

import java.util.List;

public class RegisterBootcampReportUseCase {

    private final BootcampReportRepository bootcampReportRepository;

    public RegisterBootcampReportUseCase(BootcampReportRepository bootcampReportRepository) {
        this.bootcampReportRepository = bootcampReportRepository;
    }

    public Mono<BootcampReport> register(BootcampReport bootcampReport) {
        List<CapabilityReport> capabilities =
            bootcampReport.getCapabilities() != null ? bootcampReport.getCapabilities() : List.of();

        int capabilityCount = capabilities.size();
        int technologyCount = (int) capabilities.stream()
            .filter(capabilityReport -> capabilityReport.getTechnologies() != null)
            .flatMap(capabilityReport -> capabilityReport.getTechnologies().stream())
            .map(TechnologyReport::getId)
            .distinct()
            .count();

        BootcampReport reportToSave = new BootcampReport(
            null,
            bootcampReport.getBootcampId(),
            bootcampReport.getName(),
            bootcampReport.getDescription(),
            bootcampReport.getLaunchDate(),
            bootcampReport.getDuration(),
            capabilityCount,
            technologyCount,
            0,
            capabilities,
            List.of()
        );

        return bootcampReportRepository.save(reportToSave);
    }
}
