import {token, header} from '../util/csrf.js'

console.log(token)

const addWorkshopButton = document.getElementById("addWorkshopButton");
addWorkshopButton.addEventListener("click", addWorkshop)

const nameWorkshop = document.getElementById("workshopName");
const locationWorkshop = document.getElementById("location");
const ownerSelect = document.getElementById("owner");

async function addWorkshop(event){
    event.preventDefault();
    const selectedOwner = ownerSelect.value;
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
        window.location.href = "/admin/workshop"; // bandaid fix to properly update the row
    }

}

const workshopTable = document.getElementById("workshopTable");

function addWorkshopTable(workshop){
    const tableRow = document.createElement("tr");

    tableRow.innerHTML = `
         <td>${workshop.name}</td>
        <td>${workshop.location}</td>
        <td>${workshop.ownerName}</td>
        <td>⋮</td>
    `
    workshopTable.appendChild(tableRow);
}

