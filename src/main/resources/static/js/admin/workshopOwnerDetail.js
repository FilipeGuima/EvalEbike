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

});
