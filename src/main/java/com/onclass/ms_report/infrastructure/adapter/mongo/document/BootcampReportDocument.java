package com.onclass.ms_report.infrastructure.adapter.mongo.document;

import com.onclass.ms_report.domain.model.CapabilityReport;
import com.onclass.ms_report.domain.model.EnrolledPerson;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDate;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "bootcamp_reports")
public class BootcampReportDocument {
    @Id
    private String id;

    @Indexed(unique = true)
    private Long bootcampId;

    private String name;
    private String description;
    private LocalDate launchDate;
    private Integer duration;
    private Integer capabilityCount;
    private Integer technologyCount;

    @Indexed
    private Integer enrolledPersonsCount;

    private List<CapabilityReport> capabilities;
    private List<EnrolledPerson> enrolledPersons;
}
