import {token, header} from '../util/csrf.js'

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
    var workshops = document.getElementById("workshopOwner");

    fetch(`/api/workshops/${workshopOwner.userId}`)
        .then(response => response.json())
        .then(data => {
            workshops.innerHTML = "";
            if (data.length > 0) {
                data.forEach( workshop => {
                    const item = document.createElement("p")
                    item.textContent = `${workshop.name}`;
                    workshops.appendChild(item);
                })
            } else {
                workshops.textContent = "-";
            }
        })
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
                method: "POST",
                headers: {
                    "Content-Type": "application/json",
                    [header]: token
                }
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
