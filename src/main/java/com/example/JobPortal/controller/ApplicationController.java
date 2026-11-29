package com.example.JobPortal.controller;
import java.util.List;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.example.JobPortal.dto.ApplicationDTO;
import com.example.JobPortal.entity.Application;
import com.example.JobPortal.service.ApplicationService;
import org.springframework.web.bind.annotation.RequestParam;
@RestController
@RequestMapping("/applications")
public class ApplicationController {
	 private ApplicationService applicationService;

	    public ApplicationController(ApplicationService applicationService) {
	        this.applicationService = applicationService;
	    }

	    @PostMapping
	    public Application applyForJob(@RequestBody Application application) {
	        return applicationService.applyForJob(application);
	    }
	    @GetMapping
	    public List<ApplicationDTO> getMyApplications(
	            @RequestParam int userId) {

	        List<Application> applications =
	                applicationService.getApplicationsByUserId(userId);

	        return applications.stream()
	                .map(applicationService::convertToDTO)
	                .toList();
	    }
	    @GetMapping("/recruiter/{recruiterProfileId}")
	    public List<ApplicationDTO> getRecruiterApplications(
	            @PathVariable int recruiterProfileId) {

	        List<Application> applications =
	                applicationService.getApplicationsByRecruiter(recruiterProfileId);

	        return applications.stream()
	                .map(applicationService::convertToDTO)
	                .toList();
	    }
	    @GetMapping("/{id}")
	    public ApplicationDTO getApplicationById(@PathVariable int id) {

	        Application application = applicationService.getApplicationById(id);

	        if (application == null) {
	            return null;
	        }

	        return applicationService.convertToDTO(application);
	    }
	   
	    @PreAuthorize("hasRole('RECRUITER')")
	    @PutMapping("/{id}")
	    public ApplicationDTO updateApplicationStatus(
	            @PathVariable int id,
	            @RequestBody Application application) {

	        Application updatedApplication =
	                applicationService.updateApplicationStatus(
	                        id, application.getStatus());

	        if (updatedApplication == null) {
	            return null;
	        }

	        return applicationService.convertToDTO(updatedApplication);
	    }
	    @DeleteMapping("/{id}")
	    public String deleteApplication(@PathVariable int id) {
	        applicationService.deleteApplication(id);
	        return "Application deleted successfully";
	    }
	    @GetMapping("/{id}/job")
	    public Object getJobForApplication(@PathVariable int id) {

	        Application application = applicationService.getApplicationById(id);

	        if (application == null) {
	            return "Application not found";
	        }

	        return applicationService.getJobForApplication(application.getJob().getId());
	    }

}
