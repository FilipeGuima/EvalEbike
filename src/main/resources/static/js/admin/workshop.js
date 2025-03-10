console.log("workshop js working")

const addWorkshopButton = document.getElementById("addWorkshopButton");
addWorkshopButton.addEventListener("click", addWorkshop)

const nameWorkshop = document.getElementById("workshopName");
const locationWorkshop = document.getElementById("location");
const selectedOwner = document.getElementById("owner").value;
async function addWorkshop(event){
    event.preventDefault();

    const response = await fetch(`/api/admins/addWorkshop`, {
        method : "POST",
        headers: {
            "Accept": "application/json",
            "Content-Type": "application/json"
        },
        body: JSON.stringify(
            {
                name: nameWorkshop,
                location: locationWorkshop,
                ownerId: parseInt(selectedOwner)
            })
    });

    if (response.status == 201) {
        const createdWorkshop = await response.json();
        addWorkshopTable(createdWorkshop)
    }

}

const workshopTable = document.getElementById("workshopTable");

function addWorkshopTable(workshop){
    const tableRow = document.createElement("tr");

    tableRow.innerHTML = `
         <td>${workshop.name}</td>
        <td>${workshop.location}</td>
        <td>"try out"</td>
        <td>⋮</td>
    `
    workshopTable.appendChild(tableRow);
}

