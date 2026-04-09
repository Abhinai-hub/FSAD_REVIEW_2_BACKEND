package com.placement.controller;

import com.placement.dto.JobDTO;
import com.placement.model.User;
import com.placement.service.JobService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/jobs")
@RequiredArgsConstructor
public class JobController {

    private final JobService jobService;

    // Public: filter/search jobs
    @GetMapping("/filter")
    public ResponseEntity<List<JobDTO.Response>> filterJobs(
            @RequestParam(required = false) String location,
            @RequestParam(required = false) String title,
            @RequestParam(required = false) Double minSalary) {
        return ResponseEntity.ok(jobService.filterJobs(location, title, minSalary));
    }

    // All authenticated users can view jobs
    @GetMapping
    public ResponseEntity<List<JobDTO.Response>> getAllJobs() {
        return ResponseEntity.ok(jobService.getAllJobs());
    }

    @GetMapping("/{id}")
    public ResponseEntity<JobDTO.Response> getJobById(@PathVariable Long id) {
        return ResponseEntity.ok(jobService.getJobById(id));
    }

    // Employer: get own jobs
    @GetMapping("/my")
    @PreAuthorize("hasRole('EMPLOYER')")
    public ResponseEntity<List<JobDTO.Response>> getMyJobs(@AuthenticationPrincipal User user) {
        return ResponseEntity.ok(jobService.getJobsByEmployer(user));
    }

    // Employer: create job
    @PostMapping
    @PreAuthorize("hasRole('EMPLOYER')")
    public ResponseEntity<JobDTO.Response> createJob(@Valid @RequestBody JobDTO.Request request,
                                                      @AuthenticationPrincipal User user) {
        return ResponseEntity.ok(jobService.createJob(request, user));
    }

    // Employer: update job
    @PutMapping("/{id}")
    @PreAuthorize("hasRole('EMPLOYER')")
    public ResponseEntity<JobDTO.Response> updateJob(@PathVariable Long id,
                                                      @Valid @RequestBody JobDTO.Request request,
                                                      @AuthenticationPrincipal User user) {
        return ResponseEntity.ok(jobService.updateJob(id, request, user));
    }

    // Employer or Admin: delete job
    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('EMPLOYER', 'ADMIN')")
    public ResponseEntity<Void> deleteJob(@PathVariable Long id,
                                           @AuthenticationPrincipal User user) {
        jobService.deleteJob(id, user);
        return ResponseEntity.noContent().build();
    }
}
