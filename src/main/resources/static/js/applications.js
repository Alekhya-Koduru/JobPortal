console.log("Applications JavaScript is working");

const user = JSON.parse(localStorage.getItem("user"));

fetch(`/applications?userId=${user.id}`, {
    headers: {
        "Authorization": "Bearer " + localStorage.getItem("token")
    }
})
.then(response => response.json())
.then(applications => {

    console.log("Applications received:", applications);

    const applicationList =
        document.getElementById("application-list");

    applications.forEach(application => {

        fetch(`/applications/${application.id}/job`, {
            headers: {
                "Authorization": "Bearer " + localStorage.getItem("token")
            }
        })
        .then(response => response.json())
        .then(job => {

            const applicationCard =
                document.createElement("div");

            applicationCard.className = "job-card";

            applicationCard.innerHTML = `

                <h3>${job.title}</h3>

                <p>
                    <strong>Company:</strong>
                    ${job.companyName}
                </p>

                <p>
                    <strong>Location:</strong>
                    ${job.location}
                </p>

                <p>
                    <strong>Salary:</strong>
                    ₹${job.salary}
                </p>

                <p>
                    <strong>Skills:</strong>
                    ${job.skills}
                </p>

                <p>
                    <strong>Application Status:</strong>
                    ${application.status}
                </p>

                <p>
                    <strong>Application ID:</strong>
                    ${application.id}
                </p>

            `;

            applicationList.appendChild(applicationCard);

        })
        .catch(error => {

            console.log("Job details error:", error);

        });

    });

})
.catch(error => {

    console.log("Applications error:", error);

});