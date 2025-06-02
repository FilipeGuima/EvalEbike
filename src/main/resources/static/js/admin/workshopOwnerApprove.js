import {token, header} from '../util/csrf.js'

document.addEventListener("DOMContentLoaded", function () {
    const workshopOwnerData = sessionStorage.getItem("selectedWorkshopOwner");

    if (!workshopOwnerData) {
        console.error("No workshop owner data found in session storage for 'selectedWorkshopOwner'.");
        return;
    }

    const workshopOwner = JSON.parse(workshopOwnerData);

    if (!workshopOwner || typeof workshopOwner.userId === 'undefined') {
        console.error("Workshop owner data is invalid or missing userId:", workshopOwner);
        return;
    }

    const nameOwnerElem = document.getElementById("nameOwner");
    const firstNameOwnerElem = document.getElementById("firstNameOwner");
    const lastNameOwnerElem = document.getElementById("lastNameOwner");
    const emailOwnerElem = document.getElementById("emailOwner");

    if (nameOwnerElem) nameOwnerElem.textContent = `${workshopOwner.firstName} ${workshopOwner.lastName}`;
    if (firstNameOwnerElem) firstNameOwnerElem.textContent = workshopOwner.firstName;
    if (lastNameOwnerElem) lastNameOwnerElem.textContent = workshopOwner.lastName;
    if (emailOwnerElem) emailOwnerElem.textContent = workshopOwner.email;

    const hiddenUserIdInput = document.getElementById('approvalUserId'); // Assuming this ID exists in your approveWorkshopOwner.html
    if (hiddenUserIdInput) {
        hiddenUserIdInput.value = workshopOwner.userId;
    } else {
        console.warn('Hidden input field with id "approvalUserId" for deny action not found. Deny approval may not work correctly.');
    }

    var workshopsDisplayElement = document.getElementById("workshopOwner");

    if (workshopsDisplayElement) {
        fetch(`/api/workshops/${workshopOwner.userId}`)
            .then(response => {
                if (!response.ok) {
                    throw new Error(`HTTP error! status: ${response.status}`);
                }
                return response.json();
            })
            .then(data => {
                workshopsDisplayElement.innerHTML = "";
                if (data.length > 0) {
                    data.forEach(workshop => {
                        const item = document.createElement("p");
                        item.textContent = `${workshop.name}`;
                        workshopsDisplayElement.appendChild(item);
                    });
                } else {
                    workshopsDisplayElement.textContent = "-";
                }
            })
            .catch(error => {
                console.error("Error fetching workshops:", error);
                workshopsDisplayElement.textContent = "Error loading workshops.";
            });
    } else {
        console.warn('Element with id "workshopOwner" to display workshops not found.');
    }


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

            if (response.ok) {
                alert("WorkshopOwner approved successfully!");
                window.location.href = "/admin/users";
            } else if (response.status === 404) {
                alert("WorkshopOwner not found!");
            } else {
                let errorMsg = "Something went wrong during approval!";
                try {
                    const errorData = await response.json();
                    errorMsg = errorData.message || errorMsg;
                } catch (e) {
                    errorMsg = response.statusText || errorMsg;
                }
                alert(`Error: ${errorMsg}`);
            }
        } catch (error) {
            console.error("Network error:", error);
            alert("Network error occurred. Please check your connection.");
        }
    }

    if (updateButton) {
        updateButton.addEventListener("click", async function(e) {
            e.preventDefault();
            await updateWorkshopOwner();
        });
    } else {
        console.warn('Confirm button with id "confirmWorkshopOwner" not found.');
    }
});