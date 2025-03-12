document.addEventListener("DOMContentLoaded", function() {
    const checkboxes = document.querySelectorAll(".checklist-item");
    const inputs = document.querySelectorAll("input[type='text']");
    const confirmBtn = document.getElementById("confirmPreTestBtn");

    function validateForm() {
        const allChecked = Array.from(checkboxes).every(cb => cb.checked);
        const allFilled = Array.from(inputs).every(input => input.value.trim() !== "");

        confirmBtn.disabled = !(allChecked && allFilled);
    }

    checkboxes.forEach(cb => cb.addEventListener("change", validateForm));
    inputs.forEach(input => input.addEventListener("input", validateForm));
});