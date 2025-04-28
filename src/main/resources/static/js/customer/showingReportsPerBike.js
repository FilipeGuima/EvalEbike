const bikeRow = document.getElementById("bikeRow")

function toggleReportRow(event) {
    const row = event.currentTarget.closest("tr");
    const bikeId = row.dataset.bikeId;
    let detailsRow = row.nextElementSibling;

    if (detailsRow && detailsRow.classList.contains("details-row")) {
        detailsRow.remove();
        return;
    }

    detailsRow = createDetailsRow();
    row.after(detailsRow);
    loadReports(detailsRow);
}

function createDetailsRow() {
    const detailsRow = document.createElement("tr");
    detailsRow.classList.add("details-row");

    const reportsCell = document.createElement("td");
    reportsCell.setAttribute("colspan", "5");
    reportsCell.innerHTML = `<strong>Reports:</strong> <span class='loading'>Loading...</span>`;

    detailsRow.appendChild(reportsCell);
    return detailsRow;
}

function loadReports(detailsRow) {
    
    setTimeout(() => {
        const reports = [
            { id: 1, name: "Report 1", url: "/reports/1" },
            { id: 2, name: "Report 2", url: "/reports/2" }
        ];

        const reportsCell = detailsRow.querySelector("td");
        reportsCell.innerHTML = reports.length === 0
            ? "<strong>No reports available.</strong>"
            : reports.map(report => `
                <a href='${report.url}' target='_blank' class='btn btn-link'>
                    <i class='bi bi-file-earmark-text'></i> ${report.name}
                </a>`).join(" | ");
    }, 1000);
}

bikeRow.addEventListener("click", toggleReportRow)

