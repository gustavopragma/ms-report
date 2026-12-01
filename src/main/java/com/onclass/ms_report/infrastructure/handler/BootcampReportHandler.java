package com.onclass.ms_report.infrastructure.handler;

import com.onclass.ms_report.application.usecase.GetMostPopularBootcampUseCase;
import com.onclass.ms_report.application.usecase.RegisterBootcampReportUseCase;
import com.onclass.ms_report.application.usecase.RegisterEnrollmentReportUseCase;
import com.onclass.ms_report.domain.model.EnrolledPerson;
import com.onclass.ms_report.infrastructure.adapter.rest.dto.RegisterBootcampReportRequestDto;
import com.onclass.ms_report.infrastructure.adapter.rest.dto.RegisterEnrollmentReportRequestDto;
import com.onclass.ms_report.infrastructure.adapter.rest.mapper.BootcampReportRestMapper;
import com.onclass.ms_report.infrastructure.validation.ValidationDto;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Mono;

@Component
@RequiredArgsConstructor
public class BootcampReportHandler {

    private final RegisterBootcampReportUseCase registerBootcampReportUseCase;
    private final RegisterEnrollmentReportUseCase registerEnrollmentReportUseCase;
    private final GetMostPopularBootcampUseCase getMostPopularBootcampUseCase;
    private final BootcampReportRestMapper bootcampReportRestMapper;
    private final ValidationDto validationDto;

    public Mono<ServerResponse> registerBootcampReport(ServerRequest serverRequest) {
        return serverRequest.bodyToMono(RegisterBootcampReportRequestDto.class)
            .flatMap(validationDto::validate)
            .map(bootcampReportRestMapper::toDomain)
            .flatMap(registerBootcampReportUseCase::register)
            .map(bootcampReportRestMapper::toResponseDto)
            .flatMap(saved ->
                ServerResponse.status(HttpStatus.CREATED).bodyValue(saved));
    }

    public Mono<ServerResponse> registerEnrollment(ServerRequest serverRequest) {
        return serverRequest.bodyToMono(RegisterEnrollmentReportRequestDto.class)
            .flatMap(validationDto::validate)
            .flatMap(registerEnrollmentReportRequestDto ->
                registerEnrollmentReportUseCase.register(
                    registerEnrollmentReportRequestDto.getBootcampIds(),
                    new EnrolledPerson(
                        registerEnrollmentReportRequestDto.getName(),
                        registerEnrollmentReportRequestDto.getEmail())
                )
            )
            .then(ServerResponse.noContent().build());
    }

    public Mono<ServerResponse> getMostPopularBootcamp(ServerRequest serverRequest) {
        return getMostPopularBootcampUseCase.get()
            .map(bootcampReportRestMapper::toResponseWithCapabilitiesAndPersonsDto)
            .flatMap(bootcampReportWithCapabilitiesAndPersonsResponseDto ->
                ServerResponse.ok().bodyValue(bootcampReportWithCapabilitiesAndPersonsResponseDto));
    }
}
