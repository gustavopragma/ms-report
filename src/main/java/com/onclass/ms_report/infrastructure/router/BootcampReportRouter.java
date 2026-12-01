package com.onclass.ms_report.infrastructure.router;

import com.onclass.ms_report.domain.model.BootcampReport;
import com.onclass.ms_report.infrastructure.adapter.rest.dto.BootcampReportResponseDto;
import com.onclass.ms_report.infrastructure.adapter.rest.dto.BootcampReportWithCapabilitiesAndPersonsResponseDto;
import com.onclass.ms_report.infrastructure.adapter.rest.dto.RegisterBootcampReportRequestDto;
import com.onclass.ms_report.infrastructure.adapter.rest.dto.RegisterEnrollmentReportRequestDto;
import com.onclass.ms_report.infrastructure.handler.BootcampReportHandler;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.parameters.RequestBody;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import org.springdoc.core.annotations.RouterOperation;
import org.springdoc.core.annotations.RouterOperations;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.ErrorResponse;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.reactive.function.server.RouterFunction;
import org.springframework.web.reactive.function.server.RouterFunctions;
import org.springframework.web.reactive.function.server.ServerResponse;

import static org.springframework.web.reactive.function.server.RequestPredicates.GET;
import static org.springframework.web.reactive.function.server.RequestPredicates.POST;

@Configuration
public class BootcampReportRouter {

    @Bean
    @RouterOperations({
        @RouterOperation(
            path = "/api/v1/reports/bootcamps",
            method = RequestMethod.POST,
            beanClass = BootcampReportHandler.class,
            beanMethod = "registerBootcampReport",
            operation = @Operation(
                operationId = "registerBootcampReport",
                summary = "Register a new bootcamp report",
                requestBody = @RequestBody(required = true, content = @Content(schema = @Schema(implementation = RegisterBootcampReportRequestDto.class))),
                responses = {
                    @ApiResponse(responseCode = "201", description = "Bootcamp report created",
                        content = @Content(schema = @Schema(implementation = BootcampReportResponseDto.class))),
                    @ApiResponse(responseCode = "400", description = "Invalid input data",
                        content = @Content(schema = @Schema(implementation = ErrorResponse.class))),
                    @ApiResponse(responseCode = "500", description = "Internal server error",
                        content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
                }
            )
        ),
        @RouterOperation(
            path = "/api/v1/reports/enrollments",
            method = RequestMethod.POST,
            beanClass = BootcampReportHandler.class,
            beanMethod = "registerEnrollment",
            operation = @Operation(
                operationId = "registerEnrollment",
                summary = "Add person to bootcamp reports",
                requestBody = @RequestBody(required = true, content = @Content(schema = @Schema(implementation = RegisterEnrollmentReportRequestDto.class))),
                responses = {
                    @ApiResponse(responseCode = "204", description = "Enrollment added in report"),
                    @ApiResponse(responseCode = "400", description = "Invalid input data",
                        content = @Content(schema = @Schema(implementation = ErrorResponse.class))),
                    @ApiResponse(responseCode = "500", description = "Internal server error",
                        content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
                }
            )
        ),
        @RouterOperation(
            path = "/api/v1/reports/most-popular",
            method = RequestMethod.GET,
            beanClass = BootcampReportHandler.class,
            beanMethod = "getMostPopularBootcamp",
            operation = @Operation(
                operationId = "getMostPopularBootcamp",
                summary = "Get the bootcamp with the highest number of enrolled persons",
                responses = {
                    @ApiResponse(responseCode = "200", description = "Most popular bootcamp report",
                        content = @Content(schema = @Schema(implementation = BootcampReportWithCapabilitiesAndPersonsResponseDto.class))),
                    @ApiResponse(responseCode = "404", description = "No bootcamp reports found",
                        content = @Content(schema = @Schema(implementation = ErrorResponse.class))),
                    @ApiResponse(responseCode = "500", description = "Internal server error",
                        content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
                }
            )
        )
    })
    public RouterFunction<ServerResponse> reportRoutes(BootcampReportHandler handler) {
        return RouterFunctions
            .route(POST("/api/v1/reports/bootcamps"), handler::registerBootcampReport)
            .andRoute(POST("/api/v1/reports/enrollments"), handler::registerEnrollment)
            .andRoute(GET("/api/v1/reports/most-popular"), handler::getMostPopularBootcamp);
    }
}
