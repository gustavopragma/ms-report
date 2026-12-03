package com.onclass.ms_report.application.usecase;

import com.onclass.ms_report.domain.model.EnrolledPerson;
import com.onclass.ms_report.domain.repository.BootcampReportRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import java.util.List;

import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class RegisterEnrollmentReportUseCaseTest {

    @Mock
    private BootcampReportRepository bootcampReportRepository;

    @InjectMocks
    private RegisterEnrollmentReportUseCase registerEnrollmentReportUseCase;

    @Test
    void enrollmentSuccess() {
        List<Long> bootcampIds = List.of(1L, 2L);
        EnrolledPerson enrolledPerson = new EnrolledPerson(
            "Gustavo",
            "gustavo@gmail.com"
        );

        when(bootcampReportRepository.addEnrolledPersonToBootcamps(bootcampIds, enrolledPerson)).thenReturn(Mono.empty());

        StepVerifier.create(registerEnrollmentReportUseCase.register(bootcampIds, enrolledPerson))
            .verifyComplete();

        verify(bootcampReportRepository).addEnrolledPersonToBootcamps(bootcampIds, enrolledPerson);
    }
}
