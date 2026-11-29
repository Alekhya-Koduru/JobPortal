package com.example.JobPortal.service;
import java.util.List;
import com.example.JobPortal.dto.ApplicationDTO;
import com.example.JobPortal.repository.JobRepository;
import org.springframework.stereotype.Service;
import com.example.JobPortal.exception.DuplicateApplicationException;
import com.example.JobPortal.entity.Application;
import com.example.JobPortal.repository.ApplicationRepository;

@Service
public class ApplicationService {
	private ApplicationRepository applicationRepository;
	private JobRepository jobRepository;
    public ApplicationService(ApplicationRepository applicationRepository,JobRepository jobRepository) {
        this.applicationRepository = applicationRepository;
        this.jobRepository = jobRepository;
    }
    public Application applyForJob(Application application) {
        int userId = application.getUser().getId();
        int jobId = application.getJob().getId();
        if (applicationRepository.existsByUserIdAndJobId(userId, jobId)) {
        	throw new DuplicateApplicationException("You have already applied for this job");
        }
        application.setStatus("APPLIED");
        return applicationRepository.save(application);
    }
    public List<Application> getApplicationsByUserId(int userId) {
        return applicationRepository.findByUserId(userId);
    }
    public List<Application> getApplicationsByRecruiter(int recruiterProfileId) {
        return applicationRepository.findByJobRecruiterProfileId(recruiterProfileId);
    }
    public List<Application> getAllApplicationsForAdmin() {
        return applicationRepository.findAll();
    }

    public Application getApplicationById(int id) {
        return applicationRepository.findById(id).orElse(null);
    }

    public Application updateApplicationStatus(int id, String status) {

        if (!status.equals("APPLIED") &&
            !status.equals("UNDER_REVIEW") &&
            !status.equals("SHORTLISTED") &&
            !status.equals("REJECTED") &&
            !status.equals("SELECTED")) {

            throw new IllegalArgumentException("Invalid application status");
        }

        Application application = applicationRepository.findById(id).orElse(null);

        if (application != null) {
            application.setStatus(status);
            return applicationRepository.save(application);
        }

        return null;
    }
    public void deleteApplication(int id) {
        applicationRepository.deleteById(id);
    }
    public com.example.JobPortal.entity.Job getJobForApplication(int jobId) {

        return jobRepository.findById(jobId).orElse(null);

    }
    public ApplicationDTO convertToDTO(Application application) {

        ApplicationDTO dto = new ApplicationDTO();

        dto.setId(application.getId());
        dto.setUserId(application.getUser().getId());
        dto.setJobId(application.getJob().getId());
        dto.setStatus(application.getStatus());

        return dto;
    }
}
