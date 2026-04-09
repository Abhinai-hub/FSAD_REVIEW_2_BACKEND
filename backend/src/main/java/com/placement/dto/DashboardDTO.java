package com.placement.dto;

import lombok.Data;

@Data
public class DashboardDTO {
    private long totalStudents;
    private long totalEmployers;
    private long totalJobs;
    private long totalApplications;
    private long selectedPlacements;
    private long shortlisted;
    private long rejected;
}
