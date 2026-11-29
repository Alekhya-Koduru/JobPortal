const token = localStorage.getItem("token");

if (!token) {
    alert("Please login first.");
    window.location.href = "login.html";
}

// Load all users
function loadUsers() {

    fetch("/admin/users", {
        headers: {
            "Authorization": "Bearer " + token
        }
    })
    .then(response => {

        if (!response.ok) {
            throw new Error("Unable to load users");
        }

        return response.json();
    })
    .then(users => {

        const usersDiv = document.getElementById("users");

        usersDiv.innerHTML = "";

		users.forEach(user => {

		    usersDiv.innerHTML += `

		        <p>
		            ID: ${user.id} |
		            Name: ${user.name} |
		            Email: ${user.email} |
		            Role: ${user.role}

		            <button onclick="deleteUser(${user.id})">
		                Delete
		            </button>
		        </p>
		    `;
		});
    })
    .catch(error => {

        console.error(error);
        alert(error.message);
    });
}
function deleteUser(id) {

    if (!confirm("Are you sure you want to delete this user?")) {
        return;
    }

    fetch("/admin/users/" + id, {
        method: "DELETE",
        headers: {
            "Authorization": "Bearer " + token
        }
    })
    .then(response => {

        if (!response.ok) {
            throw new Error("Unable to delete user");
        }

        return response.text();
    })
    .then(message => {

        alert(message);

        loadUsers();
    })
    .catch(error => {

        console.error(error);
        alert(error.message);
    });
}

// Load all jobs
function loadJobs() {

    fetch("/admin/jobs", {
        headers: {
            "Authorization": "Bearer " + token
        }
    })
    .then(response => {

        if (!response.ok) {
            throw new Error("Unable to load jobs");
        }

        return response.json();
    })
    .then(jobs => {

        const jobsDiv = document.getElementById("jobs");

        jobsDiv.innerHTML = "";

        jobs.forEach(job => {

            jobsDiv.innerHTML += `
                <p>
                    ID: ${job.id} |
                    Title: ${job.title} |
                    Company: ${job.companyName} |
                    Location: ${job.location}
                </p>
            `;
        });
    })
    .catch(error => {

        console.error(error);
        alert(error.message);
    });
}


// Load all applications
function loadApplications() {

    fetch("/admin/applications", {
        headers: {
            "Authorization": "Bearer " + token
        }
    })
    .then(response => {

        if (!response.ok) {
            throw new Error("Unable to load applications");
        }

        return response.json();
    })
    .then(applications => {

        const applicationsDiv =
            document.getElementById("applications");

        applicationsDiv.innerHTML = "";

        applications.forEach(application => {

            applicationsDiv.innerHTML += `
                <p>
                    ID: ${application.id} |
                    Status: ${application.status}
                </p>
            `;
        });
    })
    .catch(error => {

        console.error(error);
        alert(error.message);
    });
}


// Logout
function logout() {

    localStorage.removeItem("token");
    localStorage.removeItem("user");

    window.location.href = "login.html";
}


// Load everything when page opens
loadUsers();
loadJobs();
loadApplications();