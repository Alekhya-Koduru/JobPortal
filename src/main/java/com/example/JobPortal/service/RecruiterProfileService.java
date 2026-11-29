package com.example.JobPortal.service;
import java.util.List;
import com.example.JobPortal.entity.Job;
import com.example.JobPortal.repository.JobRepository;

import org.springframework.stereotype.Service;

import com.example.JobPortal.entity.RecruiterProfile;
import com.example.JobPortal.repository.RecruiterProfileRepository;
import com.example.JobPortal.dto.RecruiterProfileDTO;
@Service
public class RecruiterProfileService {
	  private RecruiterProfileRepository recruiterProfileRepository;
	  private JobRepository jobRepository;
	  public RecruiterProfileService(
		        RecruiterProfileRepository recruiterProfileRepository,
		        JobRepository jobRepository) {

		    this.recruiterProfileRepository = recruiterProfileRepository;
		    this.jobRepository = jobRepository;
		}

	    public RecruiterProfile createProfile(RecruiterProfile profile) {
	        return recruiterProfileRepository.save(profile);
	    }

	    public List<RecruiterProfile> getAllProfiles() {
	        return recruiterProfileRepository.findAll();
	    }

	    public RecruiterProfile getProfileById(int id) {
	        return recruiterProfileRepository.findById(id).orElse(null);
	    }

	    public RecruiterProfile updateProfile(int id, RecruiterProfile profile) {
	        profile.setId(id);
	        return recruiterProfileRepository.save(profile);
	    }

	    public void deleteProfile(int id) {
	        recruiterProfileRepository.deleteById(id);
	    }
	    public RecruiterProfileDTO convertToDTO(RecruiterProfile profile) {

	        RecruiterProfileDTO dto = new RecruiterProfileDTO();

	        dto.setId(profile.getId());
	        dto.setUserId(profile.getUser().getId());
	        dto.setCompanyName(profile.getCompanyName());
	        dto.setPhone(profile.getPhone());
	        dto.setCompanyDescription(profile.getCompanyDescription());
	        dto.setCompanyWebsite(profile.getCompanyWebsite());
	        dto.setLocation(profile.getLocation());

	        return dto;
	    }
	    public List<Job> getJobsByRecruiter(int recruiterProfileId) {
	        return jobRepository.findJobsByRecruiterProfileId(recruiterProfileId);
	    }
}
