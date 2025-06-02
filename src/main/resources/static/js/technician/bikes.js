document.addEventListener("DOMContentLoaded", () => {
    document.querySelectorAll(".bike-row").forEach(row => {
        row.addEventListener("click", async () => {
            const bikeId = row.getAttribute("data-bike-id");
            const existingRow = row.nextElementSibling;

            if (existingRow && existingRow.classList.contains("report-row")) {
                existingRow.remove();
                return;
            }

            const reportRow = document.createElement("tr");
            reportRow.classList.add("report-row");

            const cell = document.createElement("td");
            cell.colSpan = 7;

            try {
                const response = await fetch(`/api/ebikes/${bikeId}/reports`);

                if (!response.ok) {
                    if (response.status === 404) {
                        // Bike found, but no reports
                        cell.innerHTML = "<em>No tests performed yet.</em>";
                        reportRow.appendChild(cell);
                        row.parentNode.insertBefore(reportRow, row.nextSibling);
                        return;
                    }
                    throw new Error("Failed to fetch test reports");
                }

                const reports = await response.json();

                if (reports.length === 0) {
                    cell.innerHTML = "<em>No tests performed yet.</em>";
                } else {
                    const list = document.createElement("ul");
                    list.classList.add("list-group", "mt-2");

                    reports.forEach(report => {
                        const item = document.createElement("li");
                        item.className = "list-group-item d-flex justify-content-between align-items-center";

                        const badgeClass = report.status === "COMPLETED" ? "badge bg-success" : "badge bg-secondary";

                        const statusSpan = document.createElement("span");
                        statusSpan.className = badgeClass;
                        statusSpan.textContent = `${formatStatus(report.status)}`;
                        statusSpan.style.marginRight = "5%";

                        if (report.status === "COMPLETED") {
                            const link = document.createElement("a");
                            link.href = `/evaluation/report?eBikeId=${bikeId}&testReportId=${report.id}`;
                            link.textContent = `Test ${report.id} - ${report.date} - ${report.type} Test`;
                            link.style.textDecoration = "none";
                            link.style.color = "inherit";
                            item.appendChild(link);
                        } else {
                            const span = document.createElement("span");
                            span.textContent = `Test ${report.id} - ${report.date} - ${report.type} Test`;
                            item.appendChild(span);
                        }

                        item.appendChild(statusSpan);
                        list.appendChild(item);
                    });


                    cell.appendChild(list);
                }

                reportRow.appendChild(cell);
                row.parentNode.insertBefore(reportRow, row.nextSibling);

            } catch (error) {
                console.error("Error loading reports:", error);
                cell.innerHTML = "<em class='text-danger'>Error loading reports.</em>";
                reportRow.appendChild(cell);
                row.parentNode.insertBefore(reportRow, row.nextSibling);
            }
        });
    });
});

function formatStatus(status) {
    switch (status) {
        case "NOT_STARTED":
            return "Not started";
        case "STARTED":
            return "In progress";
        case "COMPLETED":
            return "Completed";
        default:
            return status;
    }
}
