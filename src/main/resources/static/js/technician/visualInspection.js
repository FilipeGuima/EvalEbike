document.addEventListener('DOMContentLoaded', () => {
    const submitButton = document.getElementById('submitEvaluationBtn');

    function isEveryRowChecked(table) {
        const rows = table.querySelectorAll('tbody tr');
        return Array.from(rows).every(row => {
            const radios = row.querySelectorAll('input[type="radio"]');
            return Array.from(radios).some(r => r.checked);
        });
    }

    function validateForm() {
        const visualTable = document.querySelector('table:nth-of-type(1)');
        const functionalTable = document.querySelector('table:nth-of-type(2)');
        submitButton.disabled = !(isEveryRowChecked(visualTable) && isEveryRowChecked(functionalTable));
    }

    document.querySelectorAll('input[type="radio"]').forEach(radio => {
        radio.addEventListener('change', validateForm);
    });
});
