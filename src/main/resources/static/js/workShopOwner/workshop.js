import {token, header} from '../util/csrf.js'

const addWorkshopButton = document.getElementById("addWorkshopButton");
const nameWorkshop = document.getElementById("workshopName");
const locationWorkshop = document.getElementById("location");
const workshopTable = document.getElementById("workshopTable");

addWorkshopButton.addEventListener("click", async (event) => {
    event.preventDefault();

    const newWorkshop = {
        name: nameWorkshop.value,
        location: locationWorkshop.value
    };

    try {
        const response = await fetch("/api/workshops/owner", {
            method: "POST",
            headers: {
                "Accept": "application/json",
                "Content-Type": "application/json",
                [header]: token
            },
            body: JSON.stringify(newWorkshop)
        });

        if (response.status === 201) {
            const createdWorkshop = await response.json();
            addWorkshopToTable(createdWorkshop);
            nameWorkshop.value = "";
            locationWorkshop.value = "";
        } else {
            console.error("Failed to add workshop:", await response.text());
        }
    } catch (error) {
        console.error("Error submitting workshop:", error);
    }
});

function addWorkshopToTable(workshop) {
    const row = document.createElement("tr");

    row.innerHTML = `
        <td>${workshop.name}</td>
        <td>${workshop.location}</td>
        <td>⋮</td>
    `;

    workshopTable.appendChild(row);
}
