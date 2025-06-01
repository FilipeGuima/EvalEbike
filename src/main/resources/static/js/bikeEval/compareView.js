document.addEventListener("DOMContentLoaded", function () {
    // Hide all report cards on initial load
    document.querySelectorAll(".card[id$='-report1'], .card[id$='-report2']").forEach(card => {
        card.style.display = "none";
    });

    const checkAllBox = document.getElementById("checkAll");
    const checkboxes = document.querySelectorAll(".section-toggle:not(#checkAll)");

    // Function to update visibility of cards based on checkbox state
    function updateCardVisibility(checkbox) {
        const sectionId = checkbox.value;
        const card1 = document.getElementById(sectionId + "-report1");
        const card2 = document.getElementById(sectionId + "-report2");

        if (checkbox.checked) {
            if (card1) card1.style.display = "block";
            if (card2) card2.style.display = "block";
        } else {
            if (card1) card1.style.display = "none";
            if (card2) card2.style.display = "none";
        }
    }

    // Add event listeners to each category checkbox
    checkboxes.forEach(checkbox => {
        checkbox.addEventListener("change", function () {
            updateCardVisibility(checkbox);

            // Update Check All box state
            const allChecked = Array.from(checkboxes).every(cb => cb.checked);
            checkAllBox.checked = allChecked;
        });

        // Trigger the change handler on page load
        checkbox.dispatchEvent(new Event("change"));
    });

    // Add event listener to Check All box
    checkAllBox.addEventListener("change", function () {
        checkboxes.forEach(cb => {
            cb.checked = checkAllBox.checked;
            updateCardVisibility(cb);
        });
    });
});
