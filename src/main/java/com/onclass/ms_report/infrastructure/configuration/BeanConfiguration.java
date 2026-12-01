package com.onclass.ms_report.infrastructure.configuration;

import com.onclass.ms_report.application.usecase.GetMostPopularBootcampUseCase;
import com.onclass.ms_report.application.usecase.RegisterBootcampReportUseCase;
import com.onclass.ms_report.application.usecase.RegisterEnrollmentReportUseCase;
import com.onclass.ms_report.domain.repository.BootcampReportRepository;
import org.springframework.boot.autoconfigure.web.WebProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BeanConfiguration {

    @Bean
    public RegisterBootcampReportUseCase registerBootcampReportUseCase(
        BootcampReportRepository bootcampReportRepository
    ) {
        return new RegisterBootcampReportUseCase(
            bootcampReportRepository
        );
    }

    @Bean
    public RegisterEnrollmentReportUseCase registerEnrollmentReportUseCase(
        BootcampReportRepository bootcampReportRepository
    ) {
        return new RegisterEnrollmentReportUseCase(
            bootcampReportRepository
        );
    }

    @Bean
    public GetMostPopularBootcampUseCase getMostPopularBootcampUseCase(
        BootcampReportRepository bootcampReportRepository
    ) {
        return new GetMostPopularBootcampUseCase(
            bootcampReportRepository
        );
    }

    @Bean
    public WebProperties.Resources resources() {
        return new WebProperties.Resources();
    }
}
