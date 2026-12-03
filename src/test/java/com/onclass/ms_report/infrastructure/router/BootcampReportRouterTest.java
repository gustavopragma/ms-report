package com.onclass.ms_report.infrastructure.router;

import com.onclass.ms_report.application.usecase.GetMostPopularBootcampUseCase;
import com.onclass.ms_report.application.usecase.RegisterBootcampReportUseCase;
import com.onclass.ms_report.application.usecase.RegisterEnrollmentReportUseCase;
import com.onclass.ms_report.domain.exception.BusinessException;
import com.onclass.ms_report.domain.exception.ErrorCode;
import com.onclass.ms_report.domain.model.BootcampReport;
import com.onclass.ms_report.domain.model.EnrolledPerson;
import com.onclass.ms_report.infrastructure.adapter.rest.dto.CapabilityDto;
import com.onclass.ms_report.infrastructure.adapter.rest.dto.RegisterBootcampReportRequestDto;
import com.onclass.ms_report.infrastructure.adapter.rest.dto.RegisterEnrollmentReportRequestDto;
import com.onclass.ms_report.infrastructure.adapter.rest.mapper.BootcampReportRestMapper;
import com.onclass.ms_report.infrastructure.exceptionHandler.GlobalErrorWebExceptionHandler;
import com.onclass.ms_report.infrastructure.handler.BootcampReportHandler;
import com.onclass.ms_report.infrastructure.validation.ValidationDto;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.web.WebProperties;
import org.springframework.boot.webflux.test.autoconfigure.WebFluxTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.reactive.server.WebTestClient;
import reactor.core.publisher.Mono;

import java.time.LocalDate;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;

@WebFluxTest
@Import({
    BootcampReportRouter.class,
    BootcampReportHandler.class,
    BootcampReportRestMapper.class,
    ValidationDto.class,
    GlobalErrorWebExceptionHandler.class,
    WebProperties.Resources.class
})
public class BootcampReportRouterTest {

    private static final String REGISTER_BOOTCAMP_REPORT_PATH = "/api/v1/reports/bootcamps";
    private static final String REGISTER_ENROLLMENT_REPORT_PATH = "/api/v1/reports/enrollments";
    private static final String GET_MOST_POPULAR_REPORT_PATH = "/api/v1/reports/most-popular";

    @Autowired
    private WebTestClient webTestClient;

    @MockitoBean
    private RegisterBootcampReportUseCase registerBootcampReportUseCase;

    @MockitoBean
    private RegisterEnrollmentReportUseCase registerEnrollmentReportUseCase;

    @MockitoBean
    private GetMostPopularBootcampUseCase getMostPopularBootcampUseCase;

    @Test
    void registerBootcampReportSuccess() {
        RegisterBootcampReportRequestDto request = new RegisterBootcampReportRequestDto(
            1L,
            "Bootcamp Reactivo",
            "WebFlux y MongoDB",
            LocalDate.of(2026, 12, 20),
            30,
            List.of(new CapabilityDto(1L, "Backend Java", List.of()))
        );

        BootcampReport savedReport = new BootcampReport(
            null,
            1L,
            "Bootcamp Reactivo",
            "WebFlux y MongoDB",
            LocalDate.of(2026, 12, 20),
            30,
            0,
            0,
            0,
            List.of(),
            List.of()
        );

        when(registerBootcampReportUseCase.register(any(BootcampReport.class)))
            .thenReturn(Mono.just(savedReport));

        webTestClient.post()
            .uri(REGISTER_BOOTCAMP_REPORT_PATH)
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(request)
            .exchange()
            .expectStatus().isCreated()
            .expectBody()
            .jsonPath("$.bootcampId").isEqualTo(1)
            .jsonPath("$.name").isEqualTo("Bootcamp Reactivo");
    }

    @Test
    void registerEnrollmentReportSuccess() {
        RegisterEnrollmentReportRequestDto request = new RegisterEnrollmentReportRequestDto(
            List.of(1L, 2L),
            "Gustavo Pinto",
            "gustavo@example.com"
        );

        when(registerEnrollmentReportUseCase.register(
            eq(List.of(1L, 2L)),
            any(EnrolledPerson.class)
        )).thenReturn(Mono.empty());

        webTestClient.post()
            .uri(REGISTER_ENROLLMENT_REPORT_PATH)
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(request)
            .exchange()
            .expectStatus().isNoContent();
    }

    @Test
    void getMostPopularBootcamp() {
        BootcampReport report = new BootcampReport(
            null,
            1L,
            "Bootcamp Reactivo",
            "WebFlux y MongoDB",
            LocalDate.of(2026, 12, 20),
            30,
            2,
            4,
            5,
            List.of(),
            List.of(new EnrolledPerson("Gustavo Pinto", "gustavo@example.com"))
        );

        when(getMostPopularBootcampUseCase.get())
            .thenReturn(Mono.just(report));

        webTestClient.get()
            .uri(GET_MOST_POPULAR_REPORT_PATH)
            .exchange()
            .expectStatus().isOk()
            .expectBody()
            .jsonPath("$.bootcampId").isEqualTo(1)
            .jsonPath("$.name").isEqualTo("Bootcamp Reactivo")
            .jsonPath("$.enrolledPersonsCount").isEqualTo(5)
            .jsonPath("$.enrolledPersons[0].email").isEqualTo("gustavo@example.com");
    }

    @Test
    void errorWhenReportNoExists() {
        ErrorCode expectedError = ErrorCode.BOOTCAMP_REPORT_NOT_FOUND;

        when(getMostPopularBootcampUseCase.get())
            .thenReturn(Mono.error(new BusinessException(expectedError)));

        webTestClient.get()
            .uri(GET_MOST_POPULAR_REPORT_PATH)
            .exchange()
            .expectStatus().isEqualTo(expectedError.getStatusCode())
            .expectBody()
            .jsonPath("$.statusCode").isEqualTo(expectedError.getStatusCode())
            .jsonPath("$.code").isEqualTo(expectedError.getCode());
    }
}
