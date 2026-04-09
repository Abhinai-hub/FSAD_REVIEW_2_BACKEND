package com.placement.repository;

import com.placement.model.Application;
import com.placement.model.Job;
import com.placement.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface ApplicationRepository extends JpaRepository<Application, Long> {
    List<Application> findByStudent(User student);
    List<Application> findByJob(Job job);
    Optional<Application> findByStudentAndJob(User student, Job job);
    boolean existsByStudentAndJob(User student, Job job);
    long countByStatus(Application.ApplicationStatus status);
}
