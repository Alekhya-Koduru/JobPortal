package com.example.JobPortal.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.JobPortal.entity.Application;

public interface ApplicationRepository extends JpaRepository<Application, Integer> {

    boolean existsByUserIdAndJobId(int userId, int jobId);

    List<Application> findByUserId(int userId);

    List<Application> findByJobRecruiterProfileId(int recruiterProfileId);
}