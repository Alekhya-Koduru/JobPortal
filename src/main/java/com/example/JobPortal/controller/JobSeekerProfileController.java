package com.example.JobPortal.controller;
import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.JobPortal.entity.JobSeekerProfile;
import com.example.JobPortal.service.JobSeekerProfileService;

@RestController
@RequestMapping("/jobseeker-profiles")
public class JobSeekerProfileController {
	private JobSeekerProfileService jobSeekerProfileService;

    public JobSeekerProfileController(JobSeekerProfileService jobSeekerProfileService) {
        this.jobSeekerProfileService = jobSeekerProfileService;
    }

    @PostMapping
    public JobSeekerProfile createProfile(@RequestBody JobSeekerProfile profile) {
        return jobSeekerProfileService.createProfile(profile);
    }

    @GetMapping
    public List<JobSeekerProfile> getAllProfiles() {
        return jobSeekerProfileService.getAllProfiles();
    }

    @GetMapping("/{id}")
    public JobSeekerProfile getProfileById(@PathVariable int id) {
        return jobSeekerProfileService.getProfileById(id);
    }

    @PutMapping("/{id}")
    public JobSeekerProfile updateProfile(
            @PathVariable int id,
            @RequestBody JobSeekerProfile profile) {

        return jobSeekerProfileService.updateProfile(id, profile);
    }
    @DeleteMapping("/{id}")
    public String deleteProfile(@PathVariable int id) {
        jobSeekerProfileService.deleteProfile(id);
        return "Job seeker profile deleted successfully";
    }
}
