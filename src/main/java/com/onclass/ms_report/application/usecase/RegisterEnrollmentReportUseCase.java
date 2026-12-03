package com.onclass.ms_report.application.usecase;

import com.onclass.ms_report.domain.model.EnrolledPerson;
import com.onclass.ms_report.domain.repository.BootcampReportRepository;
import reactor.core.publisher.Mono;

import java.util.List;

public class RegisterEnrollmentReportUseCase {

    private final BootcampReportRepository bootcampReportRepository;

    public RegisterEnrollmentReportUseCase(BootcampReportRepository bootcampReportRepository) {
        this.bootcampReportRepository = bootcampReportRepository;
    }

    public Mono<Void> register(List<Long> bootcampIds, EnrolledPerson enrolledPerson) {
        return bootcampReportRepository.addEnrolledPersonToBootcamps(bootcampIds, enrolledPerson);
    }
}
