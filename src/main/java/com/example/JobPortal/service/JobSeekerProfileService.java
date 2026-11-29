package com.example.JobPortal.service;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.JobPortal.entity.JobSeekerProfile;
import com.example.JobPortal.repository.JobSeekerProfileRepository;

@Service
public class JobSeekerProfileService {
	 private JobSeekerProfileRepository jobSeekerProfileRepository;

	    public JobSeekerProfileService(JobSeekerProfileRepository jobSeekerProfileRepository) {
	        this.jobSeekerProfileRepository = jobSeekerProfileRepository;
	    }

	    public JobSeekerProfile createProfile(JobSeekerProfile profile) {
	        return jobSeekerProfileRepository.save(profile);
	    }

	    public List<JobSeekerProfile> getAllProfiles() {
	        return jobSeekerProfileRepository.findAll();
	    }

	    public JobSeekerProfile getProfileById(int id) {
	        return jobSeekerProfileRepository.findById(id).orElse(null);
	    }

	    public JobSeekerProfile updateProfile(int id, JobSeekerProfile profile) {
	        profile.setId(id);
	        return jobSeekerProfileRepository.save(profile);
	    }

	    public void deleteProfile(int id) {
	        jobSeekerProfileRepository.deleteById(id);
	    }
}
