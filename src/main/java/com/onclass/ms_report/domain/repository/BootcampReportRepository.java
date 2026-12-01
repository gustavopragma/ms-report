package com.onclass.ms_report.domain.repository;

import com.onclass.ms_report.domain.model.BootcampReport;
import com.onclass.ms_report.domain.model.EnrolledPerson;
import reactor.core.publisher.Mono;

import java.util.List;

public interface BootcampReportRepository {
    Mono<BootcampReport> save(BootcampReport report);
    Mono<Void> addEnrolledPersonToBootcamps(List<Long> bootcampIds, EnrolledPerson enrolledPerson);
    Mono<BootcampReport> findMostPopularBootcamp();
}
