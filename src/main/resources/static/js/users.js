window.onload = function () {
    const technicianRows = document.querySelectorAll(".clickable-row-technician");
    technicianRows.forEach(row => {
        row.addEventListener("click", async function () {
            const technicianId = row.getAttribute("data-id");
            if (!technicianId) return;
            try {
                const response = await fetch(`/api/technicians/${technicianId}`);
                if (!response.ok) throw new Error("Technician not found");
                const technician = await response.json();
                sessionStorage.setItem("selectedTechnician", JSON.stringify(technician));
                if (!technician.authorized) {
                    window.location.href = "/admin/approvetechnician";
                } else {
                    window.location.href = `/admin/user/technician?userId=${technicianId}`;
                }
            } catch (error) {
                console.error("Error fetching technician data:", error);
            }
        });
    });

    const ownerRows = document.querySelectorAll(".clickable-row-workshopOwner");
    ownerRows.forEach(row => {
        row.addEventListener("click", async function () {
            const workshopOwnerId = row.getAttribute("data-id");
            if (!workshopOwnerId) return;
            try {
                const response = await fetch(`/api/workshopowners/${workshopOwnerId}`);
                if (!response.ok) throw new Error("WorkshopOwner not found");
                const workshopOwner = await response.json();
                sessionStorage.setItem("selectedWorkshopOwner", JSON.stringify(workshopOwner));
                if (!workshopOwner.authorized) {
                    window.location.href = "/admin/approveworkshopowner";
                } else {
                    window.location.href = `/admin/user/workshopowner?userId=${workshopOwnerId}`;
                }
            } catch (error) {
                console.error("Error fetching workshop owner data:", error);
            }
        });
    });

    const customerRows = document.querySelectorAll(".clickable-row-customer");
    customerRows.forEach(row => {
        row.addEventListener("click", () => {
            const userId = row.getAttribute("data-userid");
            const role = row.getAttribute("data-role");
            if (userId && role) {
                window.location.href = `/${role}/user/customer?userId=${userId}`;
            }
        });
    });
};



