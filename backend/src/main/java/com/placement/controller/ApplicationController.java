package com.placement.controller;

import com.placement.dto.ApplicationDTO;
import com.placement.model.User;
import com.placement.service.ApplicationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/applications")
@RequiredArgsConstructor
public class ApplicationController {

    private final ApplicationService applicationService;

    // Student: apply for a job
    @PostMapping("/apply/{jobId}")
    @PreAuthorize("hasRole('STUDENT')")
    public ResponseEntity<ApplicationDTO.Response> apply(@PathVariable Long jobId,
                                                          @AuthenticationPrincipal User user) {
        return ResponseEntity.ok(applicationService.applyForJob(jobId, user));
    }

    // Student: view own applications
    @GetMapping("/my")
    @PreAuthorize("hasRole('STUDENT')")
    public ResponseEntity<List<ApplicationDTO.Response>> myApplications(@AuthenticationPrincipal User user) {
        return ResponseEntity.ok(applicationService.getMyApplications(user));
    }

    // Employer: view applicants for a job
    @GetMapping("/job/{jobId}")
    @PreAuthorize("hasAnyRole('EMPLOYER', 'ADMIN', 'PLACEMENT_OFFICER')")
    public ResponseEntity<List<ApplicationDTO.Response>> getByJob(@PathVariable Long jobId) {
        return ResponseEntity.ok(applicationService.getApplicationsByJob(jobId));
    }

    // Employer: update application status
    @PutMapping("/{id}/status")
    @PreAuthorize("hasAnyRole('EMPLOYER', 'ADMIN')")
    public ResponseEntity<ApplicationDTO.Response> updateStatus(@PathVariable Long id,
                                                                  @RequestBody ApplicationDTO.StatusUpdate body) {
        return ResponseEntity.ok(applicationService.updateStatus(id, body.getStatus()));
    }

    // Admin / Placement Officer: view all applications
    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'PLACEMENT_OFFICER')")
    public ResponseEntity<List<ApplicationDTO.Response>> getAll() {
        return ResponseEntity.ok(applicationService.getAllApplications());
    }
}
