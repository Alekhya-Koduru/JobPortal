
package com.example.JobPortal.service;

import com.example.JobPortal.entity.JobSeekerProfile;
import com.example.JobPortal.repository.JobSeekerProfileRepository;

import com.example.JobPortal.entity.Job;
import com.example.JobPortal.repository.JobRepository;

import com.example.JobPortal.entity.RecruiterProfile;
import com.example.JobPortal.repository.RecruiterProfileRepository;

import org.springframework.security.crypto.password.PasswordEncoder;

import com.example.JobPortal.dto.UserDTO;
import com.example.JobPortal.dto.AdminUserDTO;

import org.springframework.stereotype.Service;

import com.example.JobPortal.exception.EmailAlreadyExistsException;

import com.example.JobPortal.entity.User;
import com.example.JobPortal.repository.UserRepository;

import java.util.List;

import com.example.JobPortal.dto.LoginDTO;

@Service
public class UserService {

    private UserRepository userRepository;
    private RecruiterProfileRepository recruiterProfileRepository;
    private JobRepository jobRepository;
    private JobSeekerProfileRepository jobSeekerProfileRepository;
    private PasswordEncoder passwordEncoder;

    public UserService(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder,
            RecruiterProfileRepository recruiterProfileRepository,
            JobSeekerProfileRepository jobSeekerProfileRepository,
            JobRepository jobRepository) {

        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.recruiterProfileRepository = recruiterProfileRepository;
        this.jobRepository = jobRepository;
        this.jobSeekerProfileRepository = jobSeekerProfileRepository;
    }

    public User registerUser(User user) {

        if (userRepository.existsByEmail(user.getEmail())) {
            throw new EmailAlreadyExistsException("Email already registered");
        }

        user.setPassword(
                passwordEncoder.encode(user.getPassword())
        );

        return userRepository.save(user);
    }

    public User resetPassword(String email, String newPassword) {

        User user = userRepository.findByEmail(email);

        if (user == null) {
            return null;
        }

        user.setPassword(
                passwordEncoder.encode(newPassword)
        );

        return userRepository.save(user);
    }

    public User loginUser(LoginDTO loginDTO) {

        User user = userRepository.findByEmail(loginDTO.getEmail());

        if (user == null) {
            return null;
        }

        if (!passwordEncoder.matches(
                loginDTO.getPassword(),
                user.getPassword())) {

            return null;
        }

        return user;
    }

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public User getUserById(int id) {
        return userRepository.findById(id).orElse(null);
    }

    public User updateUser(int id, User user) {
        user.setId(id);
        return userRepository.save(user);
    }

    public void deleteUser(int id) {

        // Delete recruiter profile and its jobs
        RecruiterProfile recruiterProfile =
                recruiterProfileRepository.findByUserId(id);

        if (recruiterProfile != null) {

            List<Job> jobs =
                    jobRepository.findJobsByRecruiterProfileId(
                            recruiterProfile.getId());

            for (Job job : jobs) {
                jobRepository.delete(job);
            }

            recruiterProfileRepository.delete(recruiterProfile);
        }

        // Delete job seeker profile
        JobSeekerProfile jobSeekerProfile =
                jobSeekerProfileRepository.findByUserId(id);

        if (jobSeekerProfile != null) {
            jobSeekerProfileRepository.delete(jobSeekerProfile);
        }

        // Finally delete user
        userRepository.deleteById(id);
    }

    public UserDTO convertToDTO(User user) {

        UserDTO dto = new UserDTO();

        dto.setId(user.getId());
        dto.setName(user.getName());
        dto.setEmail(user.getEmail());
        dto.setRole(user.getRole());

        return dto;
    }

    public List<User> getAllUsersForAdmin() {
        return userRepository.findAll();
    }

    public AdminUserDTO convertToAdminDTO(User user) {

        AdminUserDTO dto = new AdminUserDTO();

        dto.setId(user.getId());
        dto.setName(user.getName());
        dto.setEmail(user.getEmail());
        dto.setRole(user.getRole());

        return dto;
    }
}
