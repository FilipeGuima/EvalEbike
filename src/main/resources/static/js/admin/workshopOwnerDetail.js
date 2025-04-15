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
         });
    const backButton = document.querySelector(".hBack");

    if (backButton) {
        backButton.addEventListener("click", function (e) {
            e.preventDefault();
            window.history.back();
        });
    }


});
