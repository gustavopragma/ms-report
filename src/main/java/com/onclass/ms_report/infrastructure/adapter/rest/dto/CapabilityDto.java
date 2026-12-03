package com.onclass.ms_report.infrastructure.adapter.rest.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CapabilityDto {
    private Long id;
    private String name;
    private List<TechnologyDto> technologies;
}
