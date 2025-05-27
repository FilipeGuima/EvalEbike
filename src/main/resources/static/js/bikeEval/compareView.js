document.addEventListener("DOMContentLoaded", function () {
    // Hide all report cards on initial load
    document.querySelectorAll(".card[id$='-report1'], .card[id$='-report2']").forEach(card => {
        card.style.display = "none";
    });

    // Get all category checkboxes
    const checkboxes = document.querySelectorAll(".section-toggle");

    checkboxes.forEach(checkbox => {
        checkbox.addEventListener("change", function () {
            const sectionId = checkbox.value;

            // Find the matching cards for report1 and report2
            const card1 = document.getElementById(sectionId + "-report1");
            const card2 = document.getElementById(sectionId + "-report2");

            if (checkbox.checked) {
                if (card1) card1.style.display = "block";
                if (card2) card2.style.display = "block";
            } else {
                if (card1) card1.style.display = "none";
                if (card2) card2.style.display = "none";
            }
        });

        // Trigger the change handler immediately on load to apply initial state
        checkbox.dispatchEvent(new Event('change'));
    });
});