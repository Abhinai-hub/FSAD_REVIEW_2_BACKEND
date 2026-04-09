package com.placement.service;

import com.placement.dto.ApplicationDTO;
import com.placement.exception.BadRequestException;
import com.placement.exception.ResourceNotFoundException;
import com.placement.model.Application;
import com.placement.model.Job;
import com.placement.model.User;
import com.placement.repository.ApplicationRepository;
import com.placement.repository.EmployerProfileRepository;
import com.placement.repository.JobRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ApplicationService {

    private final ApplicationRepository applicationRepository;
    private final JobRepository jobRepository;
    private final EmployerProfileRepository employerProfileRepository;

    public ApplicationDTO.Response applyForJob(Long jobId, User student) {
        Job job = jobRepository.findById(jobId)
                .orElseThrow(() -> new ResourceNotFoundException("Job not found"));

        if (applicationRepository.existsByStudentAndJob(student, job)) {
            throw new BadRequestException("You have already applied for this job");
        }

        Application application = Application.builder()
                .student(student)
                .job(job)
                .status(Application.ApplicationStatus.APPLIED)
                .appliedDate(LocalDate.now())
                .build();

        return mapToResponse(applicationRepository.save(application));
    }

    public List<ApplicationDTO.Response> getMyApplications(User student) {
        return applicationRepository.findByStudent(student)
                .stream().map(this::mapToResponse).collect(Collectors.toList());
    }

    public List<ApplicationDTO.Response> getApplicationsByJob(Long jobId) {
        Job job = jobRepository.findById(jobId)
                .orElseThrow(() -> new ResourceNotFoundException("Job not found"));
        return applicationRepository.findByJob(job)
                .stream().map(this::mapToResponse).collect(Collectors.toList());
    }

    public ApplicationDTO.Response updateStatus(Long applicationId, String status) {
        Application application = applicationRepository.findById(applicationId)
                .orElseThrow(() -> new ResourceNotFoundException("Application not found"));

        application.setStatus(Application.ApplicationStatus.valueOf(status.toUpperCase()));
        return mapToResponse(applicationRepository.save(application));
    }

    public List<ApplicationDTO.Response> getAllApplications() {
        return applicationRepository.findAll()
                .stream().map(this::mapToResponse).collect(Collectors.toList());
    }

    private ApplicationDTO.Response mapToResponse(Application app) {
        ApplicationDTO.Response res = new ApplicationDTO.Response();
        res.setId(app.getId());
        res.setJobId(app.getJob().getId());
        res.setJobTitle(app.getJob().getTitle());
        res.setLocation(app.getJob().getLocation());
        res.setSalary(app.getJob().getSalary());
        res.setStatus(app.getStatus().name());
        res.setAppliedDate(app.getAppliedDate());
        res.setStudentId(app.getStudent().getId());
        res.setStudentName(app.getStudent().getName());
        res.setStudentEmail(app.getStudent().getEmail());

        employerProfileRepository.findByUser(app.getJob().getEmployer())
                .ifPresent(ep -> res.setCompanyName(ep.getCompanyName()));

        return res;
    }
}
