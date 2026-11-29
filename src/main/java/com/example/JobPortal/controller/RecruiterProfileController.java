package com.example.JobPortal.controller;
import java.util.List;
import com.example.JobPortal.entity.Job;
import com.example.JobPortal.dto.JobDTO;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.example.JobPortal.service.JobService;
import com.example.JobPortal.entity.RecruiterProfile;
import com.example.JobPortal.service.RecruiterProfileService;
import com.example.JobPortal.dto.RecruiterProfileDTO;
@RestController
@RequestMapping("/recruiter-profiles")
public class RecruiterProfileController {
	private RecruiterProfileService recruiterProfileService;
	private JobService jobService;
	public RecruiterProfileController(
	        RecruiterProfileService recruiterProfileService,
	        JobService jobService) {

	    this.recruiterProfileService = recruiterProfileService;
	    this.jobService = jobService;
	}
    @PostMapping
    public RecruiterProfile createProfile(@RequestBody RecruiterProfile profile) {
        return recruiterProfileService.createProfile(profile);
    }

    @GetMapping
    public List<RecruiterProfileDTO> getAllProfiles() {

        List<RecruiterProfile> profiles =
                recruiterProfileService.getAllProfiles();

        return profiles.stream()
                .map(recruiterProfileService::convertToDTO)
                .toList();
    }

    @GetMapping("/{id}")
    public RecruiterProfileDTO getProfileById(@PathVariable int id) {

        RecruiterProfile profile =
                recruiterProfileService.getProfileById(id);

        if (profile == null) {
            return null;
        }

        return recruiterProfileService.convertToDTO(profile);
    }

    @PutMapping("/{id}")
    public RecruiterProfileDTO updateProfile(
            @PathVariable int id,
            @RequestBody RecruiterProfile profile) {

        RecruiterProfile updatedProfile =
                recruiterProfileService.updateProfile(id, profile);

        return recruiterProfileService.convertToDTO(updatedProfile);
    }
    @DeleteMapping("/{id}")
    public String deleteProfile(@PathVariable int id) {
        recruiterProfileService.deleteProfile(id);
        return "Recruiter profile deleted successfully";
    }
    @GetMapping("/{id}/jobs")
    public List<JobDTO> getJobsByRecruiter(@PathVariable int id) {

        List<Job> jobs = recruiterProfileService.getJobsByRecruiter(id);

        return jobs.stream()
                .map(job -> {
                    JobDTO dto = new JobDTO();

                    dto.setId(job.getId());
                    dto.setTitle(job.getTitle());
                    dto.setCompanyName(job.getCompanyName());
                    dto.setLocation(job.getLocation());
                    dto.setDescription(job.getDescription());
                    dto.setSalary(job.getSalary());
                    dto.setSkills(job.getSkills());
                    dto.setJobType(job.getJobType());

                    if (job.getRecruiterProfile() != null) {
                        dto.setRecruiterProfileId(
                                job.getRecruiterProfile().getId());
                    }

                    return dto;
                })
                .toList();
    }
    @PostMapping("/{id}/jobs")
    public JobDTO createJobForRecruiter(
            @PathVariable int id,
            @RequestBody Job job) {

        Job createdJob = jobService.createJobForRecruiter(id, job);

        return jobService.convertToDTO(createdJob);
    }
    @PutMapping("/{recruiterId}/jobs/{jobId}")
    public JobDTO updateJobForRecruiter(
            @PathVariable int recruiterId,
            @PathVariable int jobId,
            @RequestBody Job job) {

        Job updatedJob = jobService.updateJobForRecruiter(
                recruiterId, jobId, job);

        if (updatedJob == null) {
            return null;
        }

        return jobService.convertToDTO(updatedJob);
    }
    @DeleteMapping("/{recruiterId}/jobs/{jobId}")
    public String deleteJobForRecruiter(
            @PathVariable int recruiterId,
            @PathVariable int jobId) {

        boolean deleted = jobService.deleteJobForRecruiter(
                recruiterId, jobId);

        if (!deleted) {
            return "Job not found or does not belong to this recruiter";
        }

        return "Job deleted successfully";
    }
}
