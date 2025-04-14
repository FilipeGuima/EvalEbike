document.addEventListener("DOMContentLoaded", function () {
    const workshopOwnerData = sessionStorage.getItem("selectedWorkshopOwner");

    if (!workshopOwnerData) {
        console.error("No technician data found");
        return;
    }

    const workshopOwner = JSON.parse(workshopOwnerData);

    document.getElementById("nameOwner").textContent = `${workshopOwner.firstName} ${workshopOwner.lastName}`;
    document.getElementById("firstNameOwner").textContent = workshopOwner.firstName;
    document.getElementById("lastNameOwner").textContent = workshopOwner.lastName;
    document.getElementById("emailOwner").textContent = workshopOwner.email;
    document.getElementById("workshopOwner").textContent = workshopOwner.workshop ? workshopOwner.workshop.name : "-";

    const backButton = document.querySelector(".hBack");

    if (backButton) {
        backButton.addEventListener("click", function (e) {
            e.preventDefault();
            window.history.back();
        });
    }

    const updateButton = document.getElementById("confirmWorkshopOwner");


    async function updateWorkshopOwner() {
        try {
            const response = await fetch(`/api/workshopowners/${workshopOwner.userId}`, {
                method: "POST"
            });

            if (response.status === 204) {
                alert("WorkshopOwner approved successfully!");
                window.location.href = "/admin/users";
            } else if (response.status === 404) {
                alert("WorkshopOwner not found!");
            } else {
                const errorData = await response.json();
                alert(`Error: ${errorData.message || "Something went wrong!"}`);
            }
        } catch (error) {
            console.error("Network error:", error);
            alert("Network error occurred. Please check your connection.");
        }
    }

    updateButton.addEventListener("click", async function(e) {
        e.preventDefault();  // Add this line
        await updateWorkshopOwner();
    });
});
