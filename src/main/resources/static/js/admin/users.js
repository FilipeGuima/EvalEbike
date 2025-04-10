document.addEventListener("DOMContentLoaded", function () {
    const rows = document.querySelectorAll(".clickable-row");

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
                if (technician.workshop == null){
                    window.location.href = "/admin/approvetechnician";
                } else {
                    window.location.href = "/admin/technician";
                }
            } catch (error) {
                console.error("Error fetching technician data:", error);
            }
        });
    });
});
