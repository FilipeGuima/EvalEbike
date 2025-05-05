import {token, header} from '../util/csrf.js'

console.log("workshop js working")

const addWorkshopButton = document.getElementById("addWorkshopButton");
addWorkshopButton.addEventListener("click", addWorkshop)

const nameWorkshop = document.getElementById("workshopName");
const locationWorkshop = document.getElementById("location");
const ownerSelect = document.getElementById("owner");

async function addWorkshop(event){
    event.preventDefault();
    const selectedOwner = parseInt(ownerSelect.value);
    const response = await fetch(`/api/workshops`, {
        method : "POST",
        headers: {
            "Accept": "application/json",
            "Content-Type": "application/json",
            [header]: token
        },
        body: JSON.stringify(
            {
                name: nameWorkshop.value,
                location: locationWorkshop.value,
                ownerId: parseInt(selectedOwner)
            })
    });

    if (response.status == 201) {
        const createdWorkshop = await response.json();
        addWorkshopTable(createdWorkshop);
    }

}

const workshopTable = document.getElementById("workshopTable");

function addWorkshopTable(workshop){
    const tableRow = document.createElement("tr");

    const ownerName = workshop.owner ? `${workshop.owner.firstName} ${workshop.owner.lastName}` : "No Owner";

    tableRow.innerHTML = `
         <td>${workshop.name}</td>
        <td>${workshop.location}</td>
        <td>${ownerName}</td>
        <td>⋮</td>
    `
    workshopTable.appendChild(tableRow);
}

