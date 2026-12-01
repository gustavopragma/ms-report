package com.onclass.ms_report.infrastructure.adapter.mongo.repository;

import com.onclass.ms_report.domain.model.BootcampReport;
import com.onclass.ms_report.domain.model.EnrolledPerson;
import com.onclass.ms_report.domain.repository.BootcampReportRepository;
import com.onclass.ms_report.infrastructure.adapter.mongo.document.BootcampReportDocument;
import com.onclass.ms_report.infrastructure.adapter.mongo.mapper.BootcampReportDocumentMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.data.mongodb.core.ReactiveMongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.data.mongodb.core.query.Update;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

import java.util.List;


@Component
@RequiredArgsConstructor
public class BootcampReportRepositoryImpl implements BootcampReportRepository {

    private static final String ENROLLED_PERSONS_COUNT_PROPERTY = "enrolledPersonsCount";

    private final ReactiveMongoTemplate reactiveMongoTemplate;
    private final BootcampReportDocumentMapper bootcampReportDocumentMapper;

    @Override
    public Mono<BootcampReport> save(BootcampReport report) {
        BootcampReportDocument bootcampReportDocument = bootcampReportDocumentMapper.toDocument(report);
        return reactiveMongoTemplate.save(bootcampReportDocument)
            .map(bootcampReportDocumentMapper::toDomain);
    }

    @Override
    public Mono<Void> addEnrolledPersonToBootcamps(List<Long> bootcampIds, EnrolledPerson enrolledPerson) {
        Query query = Query.query(
            Criteria.where("bootcampId").in(bootcampIds)
                .and("enrolledPersons.email").ne(enrolledPerson.getEmail())
        );

        Update update = new Update()
            .inc("enrolledPersonsCount", 1)
            .addToSet("enrolledPersons", enrolledPerson);

        return reactiveMongoTemplate.updateMulti(query, update, BootcampReportDocument.class)
            .then();
    }

    @Override
    public Mono<BootcampReport> findMostPopularBootcamp() {
        Query query = new Query()
            .with(Sort.by(Sort.Direction.DESC, ENROLLED_PERSONS_COUNT_PROPERTY))
            .limit(1);

        return reactiveMongoTemplate.findOne(query, BootcampReportDocument.class)
            .map(bootcampReportDocumentMapper::toDomain);
    }
}
