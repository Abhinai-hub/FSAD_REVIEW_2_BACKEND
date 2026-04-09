package com.placement.dto;

import lombok.Data;

public class ProfileDTO {

    @Data
    public static class StudentRequest {
        private String skills;
        private String education;
        private String phone;
        private String address;
        private Double cgpa;
    }

    @Data
    public static class StudentResponse {
        private Long id;
        private Long userId;
        private String name;
        private String email;
        private String skills;
        private String resumePath;
        private String education;
        private String phone;
        private String address;
        private Double cgpa;
    }

    @Data
    public static class EmployerRequest {
        private String companyName;
        private String description;
        private String website;
        private String industry;
        private String location;
    }

    @Data
    public static class EmployerResponse {
        private Long id;
        private Long userId;
        private String name;
        private String email;
        private String companyName;
        private String description;
        private String website;
        private String industry;
        private String location;
    }
}
