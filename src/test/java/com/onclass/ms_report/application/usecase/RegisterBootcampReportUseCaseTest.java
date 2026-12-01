package com.onclass.ms_report.application.usecase;

import com.onclass.ms_report.domain.model.BootcampReport;
import com.onclass.ms_report.domain.model.CapabilityReport;
import com.onclass.ms_report.domain.model.TechnologyReport;
import com.onclass.ms_report.domain.repository.BootcampReportRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class RegisterBootcampReportUseCaseTest {

    @Mock
    private BootcampReportRepository bootcampReportRepository;

    @InjectMocks
    private RegisterBootcampReportUseCase registerBootcampReportUseCase;

    @Test
    void registerSuccess() {
        TechnologyReport java = new TechnologyReport(1L, "Java");
        TechnologyReport spring = new TechnologyReport(2L, "Spring Boot");
        CapabilityReport backend = new CapabilityReport(10L, "Backend", List.of(java, spring));
        CapabilityReport cloud = new CapabilityReport(11L, "Cloud", List.of(java));

        BootcampReport bootcampReport = new BootcampReport(
            null,
            100L,
            "Fullstack",
            "Fullstack Description",
            LocalDate.of(2026, 12, 1),
            30,
            null,
            null,
            null,
            List.of(backend, cloud),
            null
        );

        when(bootcampReportRepository.save(any(BootcampReport.class)))
            .thenAnswer(inv -> Mono.just(inv.getArgument(0)));

        StepVerifier.create(registerBootcampReportUseCase.register(bootcampReport))
            .assertNext(saved -> {
                assertEquals(2, saved.getCapabilityCount());
                assertEquals(2, saved.getTechnologyCount());
                assertEquals(0, saved.getEnrolledPersonsCount());
            })
            .verifyComplete();
    }
}
