package com.example.JobPortal.controller;

import java.util.List;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import com.example.JobPortal.entity.Application;
import com.example.JobPortal.dto.ApplicationDTO;
import com.example.JobPortal.service.ApplicationService;

import com.example.JobPortal.dto.AdminUserDTO;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.example.JobPortal.entity.Job;
import com.example.JobPortal.dto.JobDTO;
import com.example.JobPortal.service.JobService;
import com.example.JobPortal.entity.User;
import com.example.JobPortal.service.UserService;

@RestController
@RequestMapping("/admin")
public class AdminController {

    private UserService userService;
    private ApplicationService applicationService;
    private JobService jobService;
    public AdminController(
            UserService userService,
            JobService jobService,
            ApplicationService applicationService) {

        this.userService = userService;
        this.jobService = jobService;
        this.applicationService = applicationService;
    }
    @GetMapping("/users")
    public List<AdminUserDTO> getAllUsers() {

        List<User> users = userService.getAllUsersForAdmin();

        return users.stream()
                .map(userService::convertToAdminDTO)
                .toList();
    }
    @GetMapping("/jobs")
    public List<JobDTO> getAllJobs() {

        List<Job> jobs = jobService.getAllJobsForAdmin();

        return jobs.stream()
                .map(jobService::convertToDTO)
                .toList();
    }
    @GetMapping("/applications")
    public List<ApplicationDTO> getAllApplications() {

        List<Application> applications =
                applicationService.getAllApplicationsForAdmin();

        return applications.stream()
                .map(applicationService::convertToDTO)
                .toList();
    }
    @DeleteMapping("/users/{id}")
    public String deleteUser(@PathVariable int id) {

        userService.deleteUser(id);

        return "User deleted successfully";
    }
    @DeleteMapping("/jobs/{id}")
    public String deleteJob(@PathVariable int id) {

        jobService.deleteJob(id);

        return "Job deleted successfully";
    }
    @DeleteMapping("/applications/{id}")
    public String deleteApplication(@PathVariable int id) {

        applicationService.deleteApplication(id);

        return "Application deleted successfully";
    }
    
}