package com.placement.service;

import com.placement.dto.ProfileDTO;
import com.placement.exception.ResourceNotFoundException;
import com.placement.model.EmployerProfile;
import com.placement.model.StudentProfile;
import com.placement.model.User;
import com.placement.repository.EmployerProfileRepository;
import com.placement.repository.StudentProfileRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ProfileService {

    private final StudentProfileRepository studentProfileRepository;
    private final EmployerProfileRepository employerProfileRepository;

    private final String uploadDir = "./uploads";

    // ---- Student Profile ----

    public ProfileDTO.StudentResponse getStudentProfile(User user) {
        StudentProfile profile = studentProfileRepository.findByUser(user)
                .orElseThrow(() -> new ResourceNotFoundException("Student profile not found"));
        return mapStudentToResponse(profile);
    }

    public ProfileDTO.StudentResponse saveStudentProfile(User user, ProfileDTO.StudentRequest request) {
        StudentProfile profile = studentProfileRepository.findByUser(user)
                .orElse(StudentProfile.builder().user(user).build());

        profile.setSkills(request.getSkills());
        profile.setEducation(request.getEducation());
        profile.setPhone(request.getPhone());
        profile.setAddress(request.getAddress());
        profile.setCgpa(request.getCgpa());

        return mapStudentToResponse(studentProfileRepository.save(profile));
    }

    public ProfileDTO.StudentResponse uploadResume(User user, MultipartFile file) throws IOException {
        StudentProfile profile = studentProfileRepository.findByUser(user)
                .orElse(StudentProfile.builder().user(user).build());

        // Save file to uploads directory
        Path uploadPath = Paths.get(uploadDir);
        if (!Files.exists(uploadPath)) Files.createDirectories(uploadPath);

        String filename = UUID.randomUUID() + "_" + file.getOriginalFilename();
        Files.copy(file.getInputStream(), uploadPath.resolve(filename));

        profile.setResumePath("/uploads/" + filename);
        return mapStudentToResponse(studentProfileRepository.save(profile));
    }

    // ---- Employer Profile ----

    public ProfileDTO.EmployerResponse getEmployerProfile(User user) {
        EmployerProfile profile = employerProfileRepository.findByUser(user)
                .orElseThrow(() -> new ResourceNotFoundException("Employer profile not found"));
        return mapEmployerToResponse(profile);
    }

    public ProfileDTO.EmployerResponse saveEmployerProfile(User user, ProfileDTO.EmployerRequest request) {
        EmployerProfile profile = employerProfileRepository.findByUser(user)
                .orElse(EmployerProfile.builder().user(user).build());

        profile.setCompanyName(request.getCompanyName());
        profile.setDescription(request.getDescription());
        profile.setWebsite(request.getWebsite());
        profile.setIndustry(request.getIndustry());
        profile.setLocation(request.getLocation());

        return mapEmployerToResponse(employerProfileRepository.save(profile));
    }

    private ProfileDTO.StudentResponse mapStudentToResponse(StudentProfile p) {
        ProfileDTO.StudentResponse res = new ProfileDTO.StudentResponse();
        res.setId(p.getId());
        res.setUserId(p.getUser().getId());
        res.setName(p.getUser().getName());
        res.setEmail(p.getUser().getEmail());
        res.setSkills(p.getSkills());
        res.setResumePath(p.getResumePath());
        res.setEducation(p.getEducation());
        res.setPhone(p.getPhone());
        res.setAddress(p.getAddress());
        res.setCgpa(p.getCgpa());
        return res;
    }

    private ProfileDTO.EmployerResponse mapEmployerToResponse(EmployerProfile p) {
        ProfileDTO.EmployerResponse res = new ProfileDTO.EmployerResponse();
        res.setId(p.getId());
        res.setUserId(p.getUser().getId());
        res.setName(p.getUser().getName());
        res.setEmail(p.getUser().getEmail());
        res.setCompanyName(p.getCompanyName());
        res.setDescription(p.getDescription());
        res.setWebsite(p.getWebsite());
        res.setIndustry(p.getIndustry());
        res.setLocation(p.getLocation());
        return res;
    }
}
