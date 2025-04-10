document.addEventListener("DOMContentLoaded", function () {
    const technicianData = sessionStorage.getItem("selectedTechnician");

    if (!technicianData) {
        console.error("No technician data found");
        return;
    }

    const technician = JSON.parse(technicianData);

    document.getElementById("nameUser").textContent = `${technician.firstName} ${technician.lastName}`;
    document.getElementById("firstNameUser").textContent = technician.firstName;
    document.getElementById("lastNameUser").textContent = technician.lastName;
    document.getElementById("emailUser").textContent = technician.email;
    document.getElementById("workshopUser").textContent = technician.workshop ? technician.workshop.name : "-";
    document.getElementById("trainingDate").textContent = technician.trainingDate || "-";

    const backButton = document.querySelector(".hBack");

    if (backButton) {
        backButton.addEventListener("click", function (e) {
            e.preventDefault();
            window.history.back();
        });
    }
});
