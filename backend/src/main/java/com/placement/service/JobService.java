package com.placement.service;

import com.placement.dto.JobDTO;
import com.placement.exception.ResourceNotFoundException;
import com.placement.exception.UnauthorizedException;
import com.placement.model.Job;
import com.placement.model.User;
import com.placement.repository.EmployerProfileRepository;
import com.placement.repository.JobRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class JobService {

    private final JobRepository jobRepository;
    private final EmployerProfileRepository employerProfileRepository;

    public JobDTO.Response createJob(JobDTO.Request request, User employer) {
        Job job = Job.builder()
                .title(request.getTitle())
                .description(request.getDescription())
                .location(request.getLocation())
                .salary(request.getSalary())
                .eligibility(request.getEligibility())
                .deadline(request.getDeadline())
                .status(Job.JobStatus.OPEN)
                .employer(employer)
                .build();

        return mapToResponse(jobRepository.save(job));
    }

    public JobDTO.Response updateJob(Long jobId, JobDTO.Request request, User employer) {
        Job job = jobRepository.findById(jobId)
                .orElseThrow(() -> new ResourceNotFoundException("Job not found"));

        if (!job.getEmployer().getId().equals(employer.getId())) {
            throw new UnauthorizedException("You can only edit your own jobs");
        }

        job.setTitle(request.getTitle());
        job.setDescription(request.getDescription());
        job.setLocation(request.getLocation());
        job.setSalary(request.getSalary());
        job.setEligibility(request.getEligibility());
        job.setDeadline(request.getDeadline());

        return mapToResponse(jobRepository.save(job));
    }

    public void deleteJob(Long jobId, User employer) {
        Job job = jobRepository.findById(jobId)
                .orElseThrow(() -> new ResourceNotFoundException("Job not found"));

        if (!job.getEmployer().getId().equals(employer.getId()) &&
            employer.getRole() != User.Role.ADMIN) {
            throw new UnauthorizedException("You can only delete your own jobs");
        }

        jobRepository.delete(job);
    }

    public List<JobDTO.Response> getAllJobs() {
        return jobRepository.findAll().stream().map(this::mapToResponse).collect(Collectors.toList());
    }

    public List<JobDTO.Response> getJobsByEmployer(User employer) {
        return jobRepository.findByEmployer(employer).stream().map(this::mapToResponse).collect(Collectors.toList());
    }

    public JobDTO.Response getJobById(Long id) {
        return mapToResponse(jobRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Job not found")));
    }

    public List<JobDTO.Response> filterJobs(String location, String title, Double minSalary) {
        return jobRepository.filterJobs(location, title, minSalary)
                .stream().map(this::mapToResponse).collect(Collectors.toList());
    }

    // Map Job entity to response DTO
    private JobDTO.Response mapToResponse(Job job) {
        JobDTO.Response res = new JobDTO.Response();
        res.setId(job.getId());
        res.setTitle(job.getTitle());
        res.setDescription(job.getDescription());
        res.setLocation(job.getLocation());
        res.setSalary(job.getSalary());
        res.setEligibility(job.getEligibility());
        res.setDeadline(job.getDeadline());
        res.setStatus(job.getStatus() != null ? job.getStatus().name() : null);
        res.setEmployerId(job.getEmployer().getId());
        res.setEmployerName(job.getEmployer().getName());

        // Get company name from employer profile
        employerProfileRepository.findByUser(job.getEmployer())
                .ifPresent(ep -> res.setCompanyName(ep.getCompanyName()));

        return res;
    }
}
