package com.example.JobPortal.repository;
import java.util.List;
import org.springframework.data.jpa.repository.Query;
import com.example.JobPortal.entity.Job;
import org.springframework.data.jpa.repository.JpaRepository;
public interface JobRepository extends JpaRepository<Job, Integer> {
	 @Override
	    <S extends Job> S save(S job);
	 List<Job> findByTitleContainingIgnoreCase(String title);
	 List<Job> findByLocationContainingIgnoreCase(String location);
	 List<Job> findByJobTypeContainingIgnoreCase(String jobType);
	 List<Job> findBySalaryGreaterThanEqual(double salary);
	 List<Job> findByTitleContainingIgnoreCaseAndLocationContainingIgnoreCaseAndJobTypeContainingIgnoreCaseAndSalaryGreaterThanEqual(
		        String title, String location, String jobType, double salary);
	 @Query("SELECT j FROM Job j WHERE j.recruiterProfile.id = :recruiterProfileId")
	 List<Job> findJobsByRecruiterProfileId(int recruiterProfileId);
}
