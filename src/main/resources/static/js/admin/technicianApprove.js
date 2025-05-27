import {token, header} from '../util/csrf.js'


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

    const backButton = document.querySelector(".hBack");

    if (backButton) {
        backButton.addEventListener("click", function (e) {
            e.preventDefault();
            window.history.back();
        });
    }

    const searchInput = document.getElementById("workshopInput");
    const searchDropdown = document.getElementById("workshopDropdown");
    const confirmButton = document.getElementById("confirmTechnician");

    function adjustDropdownWidth(inputElement, dropdownElement) {
        dropdownElement.style.width = `${inputElement.offsetWidth}px`;
        dropdownElement.style.left = `${inputElement.offsetLeft}px`;
    }

    let workshopIdSelected =null;

    searchInput.addEventListener("input", function() {
        const query = searchInput.value.trim();
        console.log('Workshop search input:', query);  // Log search input
        if (query.length > 0) {
            fetch(`/api/workshops?search=${query}`)
                .then(response => response.json())
                .then(data => {
                    searchDropdown.innerHTML = "";

                    if (data.length > 0) {
                        data.slice(0, 5).forEach(workshop => {
                            const item = document.createElement("a");
                            item.classList.add("dropdown-item");
                            item.href = "#";
                            item.textContent = `${workshop.name}`;

                            item.addEventListener("click", function() {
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
                .catch(error => console.error('Error fetching workshop data:', error));
        } else {
            searchDropdown.style.display = "none";
        }
    });

    window.addEventListener("resize", function() {
        adjustDropdownWidth(searchInput, searchDropdown);
    });

    /**
     * @type {HTMLButtonElement}
     */
    const updateButton = document.getElementById("confirmTechnician");

    async function updateTechnician() {
        const trainingDateInput = document.getElementById("trainingDateInput").value;
        if (!workshopIdSelected) {
            alert("Please select a workshop first!");
            return;
        }
        try {
            const response = await fetch(`/api/technicians/${technician.userId}`, {
                method: "PATCH",
                headers: {
                    "Content-Type": "application/json",
                    [header]: token
                },
                body: JSON.stringify({
                    trainingDate: trainingDateInput,
                    workshop: workshopIdSelected
                })
            });

            if (response.status === 204) {
                alert("Technician updated successfully!");
                window.location.href = "/admin/users";
            } else if (response.status === 404) {
                alert("Technician or workshop not found!");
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
        await updateTechnician();
    });
});



