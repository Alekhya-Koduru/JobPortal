package com.example.JobPortal.controller;
import java.util.List;
import com.example.JobPortal.dto.JobDTO;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import com.example.JobPortal.entity.Job;
import com.example.JobPortal.service.JobService;
import org.springframework.web.bind.annotation.RequestParam;
@RestController
@RequestMapping("/jobs")
public class JobController {
	 private JobService jobService;

	    public JobController(JobService jobService) {
	        this.jobService = jobService;
	    }

	    @PostMapping
	    public Job createJob(@RequestBody Job job) {
	        return jobService.createJob(job);
	    }

	    @GetMapping
	    public List<JobDTO> getAllJobs() {

	        List<Job> jobs = jobService.getAllJobs();

	        return jobs.stream()
	                .map(jobService::convertToDTO)
	                .toList();
	    }
	    @GetMapping("/page")
	    public Page<JobDTO> getJobsWithPagination(
	            @RequestParam int page,
	            @RequestParam int size) {

	        PageRequest pageRequest = PageRequest.of(page, size);

	        Page<Job> jobs = jobService.getJobsWithPagination(pageRequest);

	        return jobs.map(jobService::convertToDTO);
	    }
	    @GetMapping("/page/sort")
	    public Page<JobDTO> getJobsWithPaginationAndSorting(
	            @RequestParam int page,
	            @RequestParam int size,
	            @RequestParam String sortBy,
	            @RequestParam String direction) {

	        Page<Job> jobs = jobService.getJobsWithPaginationAndSorting(
	                page, size, sortBy, direction);

	        return jobs.map(jobService::convertToDTO);
	    }
	    @GetMapping("/sort/salary")
	    public List<Job> getJobsSortedBySalary() {
	        return jobService.getJobsSortedBySalary();
	    }
	    @GetMapping("/sort/salary/desc")
	    public List<Job> getJobsSortedBySalaryDescending() {
	        return jobService.getJobsSortedBySalaryDescending();
	    }
	    @GetMapping("/search")
	    public List<JobDTO> searchJobs(@RequestParam String title) {

	        List<Job> jobs = jobService.searchJobs(title);

	        return jobs.stream()
	                .map(jobService::convertToDTO)
	                .toList();
	    }
	    @GetMapping("/search/location")
	    public List<Job> searchJobsByLocation(@RequestParam String location) {
	        return jobService.searchJobsByLocation(location);
	    }
	    @GetMapping("/search/jobtype")
	    public List<Job> searchJobsByJobType(@RequestParam String jobType) {
	        return jobService.searchJobsByJobType(jobType);
	    }
	    @GetMapping("/search/salary")
	    public List<Job> searchJobsByMinimumSalary(@RequestParam double salary) {
	        return jobService.searchJobsByMinimumSalary(salary);
	    }
	    @GetMapping("/search/filter")
	    public List<Job> searchJobsWithFilters(
	            @RequestParam String title,
	            @RequestParam String location,
	            @RequestParam String jobType,
	            @RequestParam double salary) {

	        return jobService.searchJobsWithFilters(
	                title, location, jobType, salary);
	    }
	    @GetMapping("/{id}")
	    public JobDTO getJobById(@PathVariable int id) {

	        Job job = jobService.getJobById(id);

	        if (job == null) {
	            return null;
	        }

	        return jobService.convertToDTO(job);
	    }
	    @PutMapping("/{id}")
	    public Job updateJob(@PathVariable int id, @RequestBody Job job) {
	        return jobService.updateJob(id, job);
	    }

	    @DeleteMapping("/{id}")
	    public String deleteJob(@PathVariable int id) {
	        jobService.deleteJob(id);
	        return "Job deleted successfully";
	    }
}
