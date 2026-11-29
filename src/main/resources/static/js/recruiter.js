console.log("Recruiter JavaScript is working");

const form = document.getElementById("jobForm");

const user = JSON.parse(localStorage.getItem("user"));
const token = localStorage.getItem("token");

form.addEventListener("submit", function(event) {

    event.preventDefault();

    const job = {
        title: document.getElementById("title").value,
        companyName: document.getElementById("companyName").value,
        location: document.getElementById("location").value,
        description: document.getElementById("description").value,
        salary: Number(document.getElementById("salary").value),
        skills: document.getElementById("skills").value,
        jobType: document.getElementById("jobType").value
    };

    fetch("/recruiter-profiles", {
        headers: {
            "Authorization": "Bearer " + token
        }
    })
    .then(response => response.json())
    .then(profiles => {

        const recruiterProfile = profiles.find(
            profile => profile.userId === user.id
        );

        if (!recruiterProfile) {
            throw new Error("Recruiter profile not found");
        }

        return fetch(`/recruiter-profiles/${recruiterProfile.id}/jobs`, {
            method: "POST",
            headers: {
                "Content-Type": "application/json",
                "Authorization": "Bearer " + token
            },
            body: JSON.stringify(job)
        });
    })
    .then(response => {

        if (!response.ok) {
            throw new Error("Failed to post job");
        }

        return response.json();
    })
    .then(data => {

        alert("Job posted successfully!");

        console.log(data);

        form.reset();
    })
    .catch(error => {

        console.error(error);

        alert(error.message);
    });

});
function loadMyJobs() {

    const user = JSON.parse(localStorage.getItem("user"));
    const token = localStorage.getItem("token");

    fetch("/recruiter-profiles", {
        headers: {
            "Authorization": "Bearer " + token
        }
    })
    .then(response => response.json())
    .then(profiles => {

        const recruiterProfile = profiles.find(
            profile => profile.userId === user.id
        );

        if (!recruiterProfile) {
            throw new Error("Recruiter profile not found");
        }

        return fetch(
            `/recruiter-profiles/${recruiterProfile.id}/jobs`,
            {
                headers: {
                    "Authorization": "Bearer " + token
                }
            }
        );
    })
    .then(response => response.json())
    .then(jobs => {

        const myJobs = document.getElementById("myJobs");

        myJobs.innerHTML = "";

        jobs.forEach(job => {

			myJobs.innerHTML += `
			    <div>
			        <h3>${job.title}</h3>
			        <p>${job.companyName}</p>
			        <p>${job.location}</p>
			        <p>Salary: ₹${job.salary}</p>
			        <p>Skills: ${job.skills}</p>

			        <button onclick="deleteJob(${job.id})">
			            Delete
			        </button>
					<button onclick="editJob(${job.id})">
					    Edit
					</button>

			        <hr>
			    </div>
			`;
        });

    })
    .catch(error => {

        console.error(error);

        document.getElementById("myJobs").innerHTML =
            "<p>Unable to load your jobs.</p>";
    });
}

loadMyJobs();
function deleteJob(jobId) {

    const user = JSON.parse(localStorage.getItem("user"));
    const token = localStorage.getItem("token");

    fetch("/recruiter-profiles", {
        headers: {
            "Authorization": "Bearer " + token
        }
    })
    .then(response => response.json())
    .then(profiles => {

        const recruiterProfile = profiles.find(
            profile => profile.userId === user.id
        );

        if (!recruiterProfile) {
            throw new Error("Recruiter profile not found");
        }

        return fetch(
            `/recruiter-profiles/${recruiterProfile.id}/jobs/${jobId}`,
            {
                method: "DELETE",
                headers: {
                    "Authorization": "Bearer " + token
                }
            }
        );
    })
    .then(response => response.text())
    .then(message => {

        alert(message);

        loadMyJobs();
    })
    .catch(error => {

        console.error(error);

        alert("Failed to delete job");
    });
}
function editJob(jobId) {

    const user = JSON.parse(localStorage.getItem("user"));
    const token = localStorage.getItem("token");

    // Find the recruiter's profile
    fetch("/recruiter-profiles", {
        headers: {
            "Authorization": "Bearer " + token
        }
    })
    .then(response => {
        if (!response.ok) {
            throw new Error("Failed to load recruiter profiles");
        }
        return response.json();
    })
    .then(profiles => {

        const recruiterProfile = profiles.find(
            profile => profile.userId === user.id
        );

        if (!recruiterProfile) {
            throw new Error("Recruiter profile not found");
        }

        // Load the existing job details
        return fetch(
            `/recruiter-profiles/${recruiterProfile.id}/jobs`,
            {
                headers: {
                    "Authorization": "Bearer " + token
                }
            }
        )
        .then(response => {
            if (!response.ok) {
                throw new Error("Failed to load jobs");
            }
            return response.json();
        })
        .then(jobs => ({
            recruiterProfile,
            job: jobs.find(job => job.id === jobId)
        }));
    })
    .then(({ recruiterProfile, job }) => {

        if (!job) {
            throw new Error("Job not found");
        }

        // Show existing values in the prompts
        const newTitle = prompt("Job Title:", job.title);
        if (newTitle === null) return;

        const newCompanyName = prompt(
            "Company Name:", job.companyName
        );
        if (newCompanyName === null) return;

        const newLocation = prompt(
            "Location:", job.location
        );
        if (newLocation === null) return;

        const newDescription = prompt(
            "Job Description:", job.description
        );
        if (newDescription === null) return;

        const newSalary = prompt(
            "Salary:", job.salary
        );
        if (newSalary === null) return;

        const newSkills = prompt(
            "Skills:", job.skills
        );
        if (newSkills === null) return;

        const newJobType = prompt(
            "Job Type:", job.jobType
        );
        if (newJobType === null) return;

        // Prepare all updated fields
        const updatedJob = {
            title: newTitle.trim(),
            companyName: newCompanyName.trim(),
            location: newLocation.trim(),
            description: newDescription.trim(),
            salary: Number(newSalary),
            skills: newSkills.trim(),
            jobType: newJobType.trim()
        };

        // Validate the entered details
        if (
            !updatedJob.title ||
            !updatedJob.companyName ||
            !updatedJob.location ||
            !updatedJob.description ||
            !updatedJob.skills ||
            !updatedJob.jobType ||
            newSalary.trim() === "" ||
            !Number.isFinite(updatedJob.salary) ||
            updatedJob.salary <= 0
        ) {
            throw new Error(
                "Please enter valid details in all fields"
            );
        }

        // Send the updated job to the backend
        return fetch(
            `/recruiter-profiles/${recruiterProfile.id}/jobs/${jobId}`,
            {
                method: "PUT",
                headers: {
                    "Content-Type": "application/json",
                    "Authorization": "Bearer " + token
                },
                body: JSON.stringify(updatedJob)
            }
        );
    })
    .then(response => {

        if (!response) {
            return;
        }

        if (!response.ok) {
            throw new Error("Failed to update job");
        }

        return response.json();
    })
    .then(data => {

        if (!data) {
            return;
        }

        alert("Job updated successfully!");

        loadMyJobs();
    })
    .catch(error => {

        console.error(error);

        alert(error.message);
    });
}