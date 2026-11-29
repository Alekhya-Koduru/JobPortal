package com.example.JobPortal.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.JobPortal.entity.JobSeekerProfile;

public interface JobSeekerProfileRepository
        extends JpaRepository<JobSeekerProfile, Integer> {

    JobSeekerProfile findByUserId(int userId);
}