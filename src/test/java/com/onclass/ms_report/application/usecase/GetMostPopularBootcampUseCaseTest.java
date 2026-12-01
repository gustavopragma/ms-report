package com.onclass.ms_report.application.usecase;

import com.onclass.ms_report.domain.exception.BusinessException;
import com.onclass.ms_report.domain.exception.ErrorCode;
import com.onclass.ms_report.domain.model.BootcampReport;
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
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class GetMostPopularBootcampUseCaseTest {

    @Mock
    private BootcampReportRepository bootcampReportRepository;

    @InjectMocks
    private GetMostPopularBootcampUseCase getMostPopularBootcampUseCase;

    @Test
    void getBootcampReportSuccess() {
        BootcampReport report = new BootcampReport(
            "123",
            10L,
            "Java WebFlux",
            "Desc",
            LocalDate.of(2026, 12, 1),
            30,
            2,
            4,
            15,
            List.of(),
            List.of()
        );

        when(bootcampReportRepository.findMostPopularBootcamp()).thenReturn(Mono.just(report));

        StepVerifier.create(getMostPopularBootcampUseCase.get())
            .expectNext(report)
            .verifyComplete();
    }

    @Test
    void errorWhenBootcampReportNotFound() {
        when(bootcampReportRepository.findMostPopularBootcamp()).thenReturn(Mono.empty());

        StepVerifier.create(getMostPopularBootcampUseCase.get())
            .expectErrorSatisfies(ex -> {
                assertEquals(BusinessException.class, ex.getClass());
                assertEquals(ErrorCode.BOOTCAMP_REPORT_NOT_FOUND, ((BusinessException) ex).getErrorCode());
            })
            .verify();
    }
}
