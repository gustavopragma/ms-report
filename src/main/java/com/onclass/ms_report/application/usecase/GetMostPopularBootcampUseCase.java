package com.onclass.ms_report.application.usecase;

import com.onclass.ms_report.domain.exception.BusinessException;
import com.onclass.ms_report.domain.exception.ErrorCode;
import com.onclass.ms_report.domain.model.BootcampReport;
import com.onclass.ms_report.domain.repository.BootcampReportRepository;
import reactor.core.publisher.Mono;

public class GetMostPopularBootcampUseCase {

    private final BootcampReportRepository bootcampReportRepository;

    public GetMostPopularBootcampUseCase(BootcampReportRepository bootcampReportRepository) {
        this.bootcampReportRepository = bootcampReportRepository;
    }

    public Mono<BootcampReport> get() {
        return bootcampReportRepository.findMostPopularBootcamp()
            .switchIfEmpty(Mono.error(new BusinessException(ErrorCode.BOOTCAMP_REPORT_NOT_FOUND)));
    }
}
