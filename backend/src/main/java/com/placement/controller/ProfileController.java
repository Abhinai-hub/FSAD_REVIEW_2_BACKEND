package com.placement.controller;

import com.placement.dto.ProfileDTO;
import com.placement.model.User;
import com.placement.service.ProfileService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@RestController
@RequestMapping("/api/profile")
@RequiredArgsConstructor
public class ProfileController {

    private final ProfileService profileService;

    // Student profile
    @GetMapping("/student")
    @PreAuthorize("hasRole('STUDENT')")
    public ResponseEntity<ProfileDTO.StudentResponse> getStudentProfile(@AuthenticationPrincipal User user) {
        return ResponseEntity.ok(profileService.getStudentProfile(user));
    }

    @PostMapping("/student")
    @PreAuthorize("hasRole('STUDENT')")
    public ResponseEntity<ProfileDTO.StudentResponse> saveStudentProfile(@AuthenticationPrincipal User user,
                                                                          @RequestBody ProfileDTO.StudentRequest request) {
        return ResponseEntity.ok(profileService.saveStudentProfile(user, request));
    }

    @PostMapping("/student/resume")
    @PreAuthorize("hasRole('STUDENT')")
    public ResponseEntity<ProfileDTO.StudentResponse> uploadResume(@AuthenticationPrincipal User user,
                                                                    @RequestParam("file") MultipartFile file) throws IOException {
        return ResponseEntity.ok(profileService.uploadResume(user, file));
    }

    // Employer profile
    @GetMapping("/employer")
    @PreAuthorize("hasRole('EMPLOYER')")
    public ResponseEntity<ProfileDTO.EmployerResponse> getEmployerProfile(@AuthenticationPrincipal User user) {
        return ResponseEntity.ok(profileService.getEmployerProfile(user));
    }

    @PostMapping("/employer")
    @PreAuthorize("hasRole('EMPLOYER')")
    public ResponseEntity<ProfileDTO.EmployerResponse> saveEmployerProfile(@AuthenticationPrincipal User user,
                                                                            @RequestBody ProfileDTO.EmployerRequest request) {
        return ResponseEntity.ok(profileService.saveEmployerProfile(user, request));
    }
}
