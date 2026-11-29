package com.example.JobPortal.entity;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
@Entity
public class Job {
	  @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private int id;
	  @ManyToOne
	  private RecruiterProfile recruiterProfile;
	    private String title;
	    private String companyName;
	    private String location;
	    private String description;
	    private double salary;
	    private String skills;
	    private String jobType;

	    public Job() {
	    }

	    public int getId() {
	        return id;
	    }

	    public void setId(int id) {
	        this.id = id;
	    }

	    public String getTitle() {
	        return title;
	    }

	    public void setTitle(String title) {
	        this.title = title;
	    }
	    public String getCompanyName() {
	        return companyName;
	    }

	    public void setCompanyName(String companyName) {
	        this.companyName = companyName;
	    }

	    public String getLocation() {
	        return location;
	    }

	    public void setLocation(String location) {
	        this.location = location;
	    }

	    public String getDescription() {
	        return description;
	    }

	    public void setDescription(String description) {
	        this.description = description;
	    }

	    public double getSalary() {
	        return salary;
	    }

	    public void setSalary(double salary) {
	        this.salary = salary;
	    }

	    public String getSkills() {
	        return skills;
	    }

	    public void setSkills(String skills) {
	        this.skills = skills;
	    }

	    public String getJobType() {
	        return jobType;
	    }

	    public void setJobType(String jobType) {
	        this.jobType = jobType;
	    }
	    public RecruiterProfile getRecruiterProfile() {
	        return recruiterProfile;
	    }

	    public void setRecruiterProfile(RecruiterProfile recruiterProfile) {
	        this.recruiterProfile = recruiterProfile;
	    }
}
