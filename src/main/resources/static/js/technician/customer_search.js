document.addEventListener('DOMContentLoaded', function () {
    const customerSearchInput = document.getElementById('customerSearchInput');

    const customerTable = document.querySelector('.table-responsive .table-hover');
    const customerTableBody = customerTable ? customerTable.querySelector('tbody') : null;

    if (customerSearchInput && customerTableBody) {
        customerSearchInput.addEventListener('input', function () {
            const searchTerm = customerSearchInput.value.toLowerCase().trim();
            const rows = customerTableBody.querySelectorAll('tr');

            rows.forEach(row => {
                if (row.cells.length > 0) {
                    const idText = row.cells[0] ? row.cells[0].textContent.toLowerCase() : '';
                    const firstName = row.cells[1] ? row.cells[1].textContent.toLowerCase() : '';
                    const lastName = row.cells[2] ? row.cells[2].textContent.toLowerCase() : '';
                    const email = row.cells[3] ? row.cells[3].textContent.toLowerCase() : '';
                    const phone = row.cells[4] ? row.cells[4].textContent.toLowerCase() : '';

                    const idNumberMatch = idText.match(/#(\s*\S+)/);
                    const searchableId = idNumberMatch ? idNumberMatch[1].trim() : idText;

                    const rowText = `${searchableId} ${firstName} ${lastName} ${email} ${phone}`;

                    const isMatch = rowText.includes(searchTerm);

                    row.style.display = isMatch ? '' : 'none';
                }
            });
        });
    } else {
        if (!customerSearchInput) {
            console.warn('Customer search input field (id="customerSearchInput") not found.');
        }
        if (!customerTableBody) {
            console.warn('Customer table body not found.');
        }
    }
});
