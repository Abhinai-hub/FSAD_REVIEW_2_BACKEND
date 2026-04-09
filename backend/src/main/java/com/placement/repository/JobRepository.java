package com.placement.repository;

import com.placement.model.Job;
import com.placement.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;

public interface JobRepository extends JpaRepository<Job, Long> {
    List<Job> findByEmployer(User employer);
    List<Job> findByStatus(Job.JobStatus status);

    @Query("SELECT j FROM Job j WHERE " +
           "(:location IS NULL OR LOWER(j.location) LIKE LOWER(CONCAT('%', :location, '%'))) AND " +
           "(:title IS NULL OR LOWER(j.title) LIKE LOWER(CONCAT('%', :title, '%'))) AND " +
           "(:minSalary IS NULL OR j.salary >= :minSalary)")
    List<Job> filterJobs(@Param("location") String location,
                         @Param("title") String title,
                         @Param("minSalary") Double minSalary);
}
