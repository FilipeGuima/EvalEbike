import { token, header } from '../util/csrf.js';

document.addEventListener('DOMContentLoaded', () => {
    const modal = new bootstrap.Modal(document.getElementById('benchModal'));
    const serialSpan = document.getElementById('modalSerialNumber');
    const workshopSpan = document.getElementById('modalWorkshop');
    const locationSpan = document.getElementById('modalLocation');
    const dateSpan = document.getElementById('modalCreationDate');
    const statusSpan = document.getElementById('modalStatus');
    const acceptButton = document.getElementById('acceptBenchBtn');

    let currentSerialNumber = null;

    document.querySelectorAll('.open-bench-modal').forEach(button => {
        button.addEventListener('click', (event) => {
            event.stopPropagation(); // Prevent row redirection

            currentSerialNumber = button.getAttribute('data-serial');
            serialSpan.textContent = currentSerialNumber;
            workshopSpan.textContent = button.getAttribute('data-workshop');
            locationSpan.textContent = button.getAttribute('data-location');
            dateSpan.textContent = button.getAttribute('data-date');
            statusSpan.textContent = button.getAttribute('data-status');

            modal.show();
        });
    });

    acceptButton.addEventListener('click', async () => {
        if (!currentSerialNumber) return;

        const response = await fetch(`/api/testbenches/${currentSerialNumber}/accept`, {
            method: "PATCH",
            headers: {
                "Accept": "application/json",
                "Content-Type": "application/json",
                [header]: token
            }
        });

        if (response.ok) {
            // Optionally update UI, reload page, or mark status
            modal.hide();
            location.reload();
        } else {
            alert("Failed to accept bench.");
        }
    });

    document.querySelectorAll('.clickable-row').forEach(row => {
        row.addEventListener('click', (event) => {
            if (event.target.closest('button')) return;
            const url = row.getAttribute('data-url');
            if (url) window.location.href = url;
        });
    });
});
