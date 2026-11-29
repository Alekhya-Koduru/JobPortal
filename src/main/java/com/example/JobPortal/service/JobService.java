package com.example.JobPortal.service;
import java.util.List;
import com.example.JobPortal.entity.RecruiterProfile;
import com.example.JobPortal.repository.RecruiterProfileRepository;
import com.example.JobPortal.dto.JobDTO;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import com.example.JobPortal.entity.Job;
import com.example.JobPortal.repository.JobRepository;
import org.springframework.data.domain.Page;
@Service
public class JobService {
	private RecruiterProfileRepository recruiterProfileRepository;
    private JobRepository jobRepository;

    public JobService(
            JobRepository jobRepository,
            RecruiterProfileRepository recruiterProfileRepository) {

        this.jobRepository = jobRepository;
        this.recruiterProfileRepository = recruiterProfileRepository;
    }

    public Job createJob(Job job) {
        return jobRepository.save(job);
    }

    public List<Job> getAllJobs() {
        return jobRepository.findAll();
    }
    public List<Job> getAllJobsForAdmin() {
        return jobRepository.findAll();
    }
    public Page<Job> getJobsWithPagination(Pageable pageable) {
        return jobRepository.findAll(pageable);
    }
    public List<Job> getJobsSortedBySalary() {
        return jobRepository.findAll(
                Sort.by(Sort.Direction.ASC, "salary"));
    }
    public List<Job> getJobsSortedBySalaryDescending() {
        return jobRepository.findAll(
                Sort.by(Sort.Direction.DESC, "salary"));
    }
    // ADD THE NEW METHOD HERE
    public Page<Job> getJobsWithPaginationAndSorting(
            int page,
            int size,
            String sortBy,
            String direction) {

        Sort.Direction sortDirection;

        if (direction.equalsIgnoreCase("desc")) {
            sortDirection = Sort.Direction.DESC;
        } else {
            sortDirection = Sort.Direction.ASC;
        }

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by(sortDirection, sortBy));

        return jobRepository.findAll(pageable);
    }


    public List<Job> searchJobs(String title) {
        return jobRepository.findByTitleContainingIgnoreCase(title);
    }
    public List<Job> searchJobsByLocation(String location) {
        return jobRepository.findByLocationContainingIgnoreCase(location);
    }

    public List<Job> searchJobsByJobType(String jobType) {
        return jobRepository.findByJobTypeContainingIgnoreCase(jobType);
    }

    public List<Job> searchJobsByMinimumSalary(double salary) {
        return jobRepository.findBySalaryGreaterThanEqual(salary);
    }
    public List<Job> searchJobsWithFilters(
            String title,
            String location,
            String jobType,
            double salary) {

        return jobRepository
                .findByTitleContainingIgnoreCaseAndLocationContainingIgnoreCaseAndJobTypeContainingIgnoreCaseAndSalaryGreaterThanEqual(
                        title, location, jobType, salary);
    }
    public Job getJobById(int id) {
        return jobRepository.findById(id).orElse(null);
    }

    public Job updateJob(int id, Job job) {
        job.setId(id);
        return jobRepository.save(job);
    }

    public void deleteJob(int id) {
        jobRepository.deleteById(id);
    }
    public JobDTO convertToDTO(Job job) {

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
    }
    public List<Job> getJobsByRecruiter(int recruiterProfileId) {
    	return jobRepository.findJobsByRecruiterProfileId(recruiterProfileId);
    }
    public Job createJobForRecruiter(int recruiterProfileId, Job job) {

        RecruiterProfile recruiterProfile =
                recruiterProfileRepository.findById(recruiterProfileId)
                .orElse(null);

        if (recruiterProfile == null) {
            return null;
        }

        job.setRecruiterProfile(recruiterProfile);

        return jobRepository.save(job);
    }
    public Job updateJobForRecruiter(
            int recruiterProfileId,
            int jobId,
            Job job) {

        Job existingJob = jobRepository.findById(jobId).orElse(null);

        if (existingJob == null) {
            return null;
        }

        if (existingJob.getRecruiterProfile() == null ||
            existingJob.getRecruiterProfile().getId() != recruiterProfileId) {
            return null;
        }

        if (job.getTitle() != null) {
            existingJob.setTitle(job.getTitle());
        }

        if (job.getCompanyName() != null) {
            existingJob.setCompanyName(job.getCompanyName());
        }

        if (job.getLocation() != null) {
            existingJob.setLocation(job.getLocation());
        }

        if (job.getDescription() != null) {
            existingJob.setDescription(job.getDescription());
        }

        if (job.getSalary() != 0) {
            existingJob.setSalary(job.getSalary());
        }

        if (job.getSkills() != null) {
            existingJob.setSkills(job.getSkills());
        }

        if (job.getJobType() != null) {
            existingJob.setJobType(job.getJobType());
        }

        return jobRepository.save(existingJob);
    }
       public boolean deleteJobForRecruiter(
            int recruiterProfileId,
            int jobId) {

        Job existingJob = jobRepository.findById(jobId).orElse(null);

        if (existingJob == null) {
            return false;
        }

        if (existingJob.getRecruiterProfile() == null ||
            existingJob.getRecruiterProfile().getId() != recruiterProfileId) {
            return false;
        }

        jobRepository.deleteById(jobId);

        return true;
    }
}
