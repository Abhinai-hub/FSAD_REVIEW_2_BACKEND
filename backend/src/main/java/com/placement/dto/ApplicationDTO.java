package com.placement.dto;

import lombok.Data;
import java.time.LocalDate;

public class ApplicationDTO {

    @Data
    public static class Response {
        private Long id;
        private Long jobId;
        private String jobTitle;
        private String companyName;
        private String location;
        private Double salary;
        private String status;
        private LocalDate appliedDate;
        private Long studentId;
        private String studentName;
        private String studentEmail;
    }

    @Data
    public static class StatusUpdate {
        private String status; // APPLIED, SHORTLISTED, REJECTED, SELECTED
    }
}
