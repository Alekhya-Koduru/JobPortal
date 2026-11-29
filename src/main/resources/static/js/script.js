console.log("JavaScript is working");
if (
    !localStorage.getItem("token") &&
    window.location.pathname !== "/login.html"
) {
    window.location.href = "/login.html";
}
function getToken() {
    return localStorage.getItem("token");
}
fetch("/jobs", {
    headers: {
        "Authorization": "Bearer " + getToken()
    }
})

    .then(response => response.json())

    .then(jobs => {

        console.log("Jobs received:", jobs);

        const jobList = document.getElementById("job-list");

        jobs.forEach(job => {

            const jobCard = document.createElement("div");

            jobCard.className = "job-card";

            jobCard.innerHTML = `
                <h3>${job.title}</h3>

                <p><strong>Company:</strong> ${job.companyName}</p>

                <p><strong>Location:</strong> ${job.location}</p>

                <p><strong>Salary:</strong> ₹${job.salary}</p>

                <p><strong>Skills:</strong> ${job.skills}</p>

                <button onclick="applyForJob(${job.id})">
                    Apply Now
                </button>
            `;

            jobList.appendChild(jobCard);

        });

    })

    .catch(error => {

        console.log("Error:", error);

    });


	function applyForJob(jobId) {

	    const user = JSON.parse(localStorage.getItem("user"));

	    const application = {

	        user: {

	            id: user.id

	        },

	        job: {

	            id: jobId

	        }

	    };

    fetch("/applications", {

        method: "POST",

		headers: {

		    "Content-Type": "application/json",

		    "Authorization": "Bearer " + getToken()

		},

        body: JSON.stringify(application)

    })

	.then(response => {

	    if (!response.ok) {
	        return response.text().then(message => {
	            throw new Error(message);
	        });
	    }

	    return response.json();

	})

	.then(data => {

	    console.log("Application submitted:", data);

	    alert("Application submitted successfully!");

	})

	.catch(error => {

	    console.log("Application error:", error);

	    alert("Application failed: " + error.message);

	});
   
}
function searchJobs() {

    const title = document.getElementById("searchInput").value;

	fetch(`/jobs/search?title=${title}`, {
	    headers: {
	        "Authorization": "Bearer " + getToken()
	    }
	})

        .then(response => response.json())

        .then(jobs => {

            const jobList = document.getElementById("job-list");

            jobList.innerHTML = "";

            jobs.forEach(job => {

                const jobCard = document.createElement("div");

                jobCard.className = "job-card";

                jobCard.innerHTML = `
                    <h3>${job.title}</h3>

                    <p><strong>Company:</strong> ${job.companyName}</p>

                    <p><strong>Location:</strong> ${job.location}</p>

                    <p><strong>Salary:</strong> ₹${job.salary}</p>

                    <p><strong>Skills:</strong> ${job.skills}</p>

                    <button onclick="applyForJob(${job.id})">
                        Apply Now
                    </button>
                `;

                jobList.appendChild(jobCard);

            });

        })

        .catch(error => {

            console.log("Search error:", error);

        });
}
function logout() {

    localStorage.removeItem("token");
    localStorage.removeItem("user");

    window.location.href = "/login.html";
}
