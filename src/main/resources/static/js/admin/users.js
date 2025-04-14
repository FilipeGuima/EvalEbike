document.addEventListener("DOMContentLoaded", function () {
    const rows = document.querySelectorAll(".clickable-row-technician");

    rows.forEach(row => {
        row.addEventListener("click", async function () {
            const technicianId = row.getAttribute("data-id");
            if (!technicianId) return;

            try {
                const response = await fetch(`/api/technicians/${technicianId}`);
                if (!response.ok) throw new Error("Technician not found");

                const technician = await response.json();
                sessionStorage.setItem("selectedTechnician", JSON.stringify(technician));
                console.log(technician)
                if (technician.authorized == false){
                    window.location.href = "/admin/approvetechnician";
                } else {
                    window.location.href = "/admin/technician";
                }
            } catch (error) {
                console.error("Error fetching technician data:", error);
            }
        });
    });

    const rowsWorkshopOwner = document.querySelectorAll(".clickable-row-workshopOwner");

    rowsWorkshopOwner.forEach(row => {
        row.addEventListener("click", async function () {
            const workshopOwnerId = row.getAttribute("data-id");
            if (!workshopOwnerId) return;

            try {
                const response = await fetch(`/api/workshopowners/${workshopOwnerId}`);
                if (!response.ok) throw new Error("WorkshopOwner not found");

                const workshopOwner = await response.json();
                sessionStorage.setItem("selectedWorkshopOwner", JSON.stringify(workshopOwner));
                console.log(workshopOwner)
                if (workshopOwner.authorized == false){
                    window.location.href = "/admin/approveworkshopowner";
                } else {
                    window.location.href = "/admin/workshopowner";
                }
            } catch (error) {
                console.error("Error fetching technician data:", error);
            }
        });
    });
});
