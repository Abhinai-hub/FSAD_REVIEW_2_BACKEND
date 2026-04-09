package com.placement.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import java.time.LocalDate;

public class JobDTO {

    @Data
    public static class Request {
        @NotBlank(message = "Title is required")
        private String title;

        @NotBlank(message = "Description is required")
        private String description;

        private String location;
        private Double salary;
        private String eligibility;
        private LocalDate deadline;
    }

    @Data
    public static class Response {
        private Long id;
        private String title;
        private String description;
        private String location;
        private Double salary;
        private String eligibility;
        private LocalDate deadline;
        private String status;
        private String employerName;
        private String companyName;
        private Long employerId;
    }
}
