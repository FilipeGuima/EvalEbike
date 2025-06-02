import {token, header} from '../util/csrf.js'

document.addEventListener("DOMContentLoaded", function () {
    const technicianData = sessionStorage.getItem("selectedTechnician");

    if (!technicianData) {
        console.error("No technician data found in session storage for 'selectedTechnician'.");
        return;
    }

    const technician = JSON.parse(technicianData);

    if (!technician || typeof technician.userId === 'undefined') {
        console.error("Technician data is invalid or missing userId:", technician);
        return;
    }

    document.getElementById("nameUser").textContent = `${technician.firstName} ${technician.lastName}`;
    document.getElementById("firstNameUser").textContent = technician.firstName;
    document.getElementById("lastNameUser").textContent = technician.lastName;
    document.getElementById("emailUser").textContent = technician.email;

    const hiddenUserIdInput = document.getElementById('approvalUserId');
    if (hiddenUserIdInput) {
        hiddenUserIdInput.value = technician.userId;
    } else {
        console.warn('Hidden input field with id "approvalUserId" for deny action not found.');
    }

    const backButton = document.querySelector(".hBack");
    if (backButton) {
        backButton.addEventListener("click", function (e) {
            e.preventDefault();
            window.history.back();
        });
    }

    const searchInput = document.getElementById("workshopInput");
    const searchDropdown = document.getElementById("workshopDropdown");
    const confirmApprovalButton = document.getElementById("confirmTechnician");
    const confirmApprovalForm = document.getElementById('confirmApprovalForm');

    if (!searchInput || !searchDropdown || !confirmApprovalButton || !confirmApprovalForm) {
        console.error("One or more critical elements for approval are missing from the DOM.");
        return;
    }

    function adjustDropdownWidth(inputElement, dropdownElement) {
        dropdownElement.style.width = `${inputElement.offsetWidth}px`;
        dropdownElement.style.left = `${inputElement.offsetLeft}px`;
    }

    let workshopIdSelected = null;

    searchInput.addEventListener("input", function() {
        const query = searchInput.value.trim();
        if (query.length > 0) {
            fetch(`/api/workshops?search=${query}`)
                .then(response => {
                    if (!response.ok) throw new Error(`HTTP error! status: ${response.status}`);
                    return response.json();
                })
                .then(data => {
                    searchDropdown.innerHTML = "";
                    if (data.length > 0) {
                        data.slice(0, 5).forEach(workshop => {
                            const item = document.createElement("a");
                            item.classList.add("dropdown-item");
                            item.href = "#";
                            item.textContent = `${workshop.name}`;
                            item.addEventListener("click", function(e) {
                                e.preventDefault();
                                searchInput.value = `${workshop.name}`;
                                searchDropdown.style.display = "none";
                                workshopIdSelected = workshop.workshopId;
                            });
                            searchDropdown.appendChild(item);
                        });
                        adjustDropdownWidth(searchInput, searchDropdown);
                        searchDropdown.style.display = "block";
                    } else {
                        searchDropdown.style.display = "none";
                    }
                })
                .catch(error => {
                    console.error('Error fetching workshop data:', error);
                    searchDropdown.style.display = "none";
                });
        } else {
            searchDropdown.style.display = "none";
            workshopIdSelected = null;
        }
    });

    document.addEventListener('click', function(event) {
        if (searchInput && searchDropdown && !searchInput.contains(event.target) && !searchDropdown.contains(event.target)) {
            searchDropdown.style.display = 'none';
        }
    });

    window.addEventListener("resize", function() {
        if (searchInput && searchDropdown && searchDropdown.style.display === "block") {
            adjustDropdownWidth(searchInput, searchDropdown);
        }
    });

    async function processTechnicianApproval() {
        const trainingDateValue = document.getElementById("trainingDateInput").value;

        if (!workshopIdSelected) {
            alert("Please select a valid workshop from the dropdown!");
            searchInput.focus();
            return;
        }

        // Note: HTML5 'required' validation for trainingDateValue (if set in HTML)
        // is handled by confirmApprovalForm.checkValidity() before this function is called.

        try {
            const response = await fetch(`/api/technicians/${technician.userId}`, {
                method: "PATCH",
                headers: {
                    "Content-Type": "application/json",
                    [header]: token
                },
                body: JSON.stringify({
                    trainingDate: trainingDateValue,
                    workshop: workshopIdSelected // CORRECTED KEY
                })
            });

            if (response.status === 204 || response.ok) {
                alert("Technician approved successfully!");
                window.location.href = "/admin/users";
            } else if (response.status === 404) {
                alert("Technician or workshop not found!");
            } else {
                let errorMsg = "Something went wrong during approval!";
                try {
                    const errorData = await response.json();
                    errorMsg = errorData.message || errorMsg;
                } catch (e) { errorMsg = response.statusText || errorMsg; }
                alert(`Error: ${errorMsg}`);
            }
        } catch (error) {
            console.error("Network error during approval:", error);
            alert("Network error occurred. Please check your connection.");
        }
    }

    confirmApprovalButton.addEventListener("click", async function(e) {
        e.preventDefault();

        if (!confirmApprovalForm.checkValidity()) {
            confirmApprovalForm.reportValidity();
            return;
        }
        await processTechnicianApproval();
    });
});