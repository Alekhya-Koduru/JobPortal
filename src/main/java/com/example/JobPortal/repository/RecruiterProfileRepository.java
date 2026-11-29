package com.example.JobPortal.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.JobPortal.entity.RecruiterProfile;

public interface RecruiterProfileRepository extends JpaRepository<RecruiterProfile, Integer> {

    @Override
    <S extends RecruiterProfile> S save(S profile);

    @Override
    List<RecruiterProfile> findAll();

    @Override
    java.util.Optional<RecruiterProfile> findById(Integer id);

    @Override
    void deleteById(Integer id);
    RecruiterProfile findByUserId(int userId);
}