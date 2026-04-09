package com.placement.service;

import com.placement.dto.DashboardDTO;
import com.placement.model.Application;
import com.placement.model.User;
import com.placement.repository.ApplicationRepository;
import com.placement.repository.JobRepository;
import com.placement.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class DashboardService {

    private final UserRepository userRepository;
    private final JobRepository jobRepository;
    private final ApplicationRepository applicationRepository;

    public DashboardDTO getStats() {
        DashboardDTO dto = new DashboardDTO();
        dto.setTotalStudents(userRepository.findByRole(User.Role.STUDENT).size());
        dto.setTotalEmployers(userRepository.findByRole(User.Role.EMPLOYER).size());
        dto.setTotalJobs(jobRepository.count());
        dto.setTotalApplications(applicationRepository.count());
        dto.setSelectedPlacements(applicationRepository.countByStatus(Application.ApplicationStatus.SELECTED));
        dto.setShortlisted(applicationRepository.countByStatus(Application.ApplicationStatus.SHORTLISTED));
        dto.setRejected(applicationRepository.countByStatus(Application.ApplicationStatus.REJECTED));
        return dto;
    }
}
