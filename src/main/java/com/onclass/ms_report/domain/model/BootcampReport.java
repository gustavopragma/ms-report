package com.onclass.ms_report.domain.model;

import java.time.LocalDate;
import java.util.List;

public class BootcampReport {
    private String id;
    private Long bootcampId;
    private String name;
    private String description;
    private LocalDate launchDate;
    private Integer duration;
    private Integer capabilityCount;
    private Integer technologyCount;
    private Integer enrolledPersonsCount;
    private List<CapabilityReport> capabilities;
    private List<EnrolledPerson> enrolledPersons;

    public BootcampReport() {}

    public BootcampReport(
        String id,
        Long bootcampId,
        String name,
        String description,
        LocalDate launchDate,
        Integer duration,
        Integer capabilityCount,
        Integer technologyCount,
        Integer enrolledPersonsCount,
        List<CapabilityReport> capabilities,
        List<EnrolledPerson> enrolledPersons
    ) {
        this.id = id;
        this.bootcampId = bootcampId;
        this.name = name;
        this.description = description;
        this.launchDate = launchDate;
        this.duration = duration;
        this.capabilityCount = capabilityCount;
        this.technologyCount = technologyCount;
        this.enrolledPersonsCount = enrolledPersonsCount;
        this.capabilities = capabilities;
        this.enrolledPersons = enrolledPersons;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Long getBootcampId() {
        return bootcampId;
    }

    public void setBootcampId(Long bootcampId) {
        this.bootcampId = bootcampId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public LocalDate getLaunchDate() {
        return launchDate;
    }

    public void setLaunchDate(LocalDate launchDate) {
        this.launchDate = launchDate;
    }

    public Integer getDuration() {
        return duration;
    }

    public void setDuration(Integer duration) {
        this.duration = duration;
    }

    public Integer getCapabilityCount() {
        return capabilityCount;
    }

    public void setCapabilityCount(Integer capabilityCount) {
        this.capabilityCount = capabilityCount;
    }

    public Integer getTechnologyCount() {
        return technologyCount;
    }

    public void setTechnologyCount(Integer technologyCount) {
        this.technologyCount = technologyCount;
    }

    public Integer getEnrolledPersonsCount() {
        return enrolledPersonsCount;
    }

    public void setEnrolledPersonsCount(Integer enrolledPersonsCount) {
        this.enrolledPersonsCount = enrolledPersonsCount;
    }

    public List<CapabilityReport> getCapabilities() {
        return capabilities;
    }

    public void setCapabilities(List<CapabilityReport> capabilities) {
        this.capabilities = capabilities;
    }

    public List<EnrolledPerson> getEnrolledPersons() {
        return enrolledPersons;
    }

    public void setEnrolledPersons(List<EnrolledPerson> enrolledPersons) {
        this.enrolledPersons = enrolledPersons;
    }
}
