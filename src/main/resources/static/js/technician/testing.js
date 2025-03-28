document.addEventListener("DOMContentLoaded", function () {
    console.log("JS Loaded"); // Debugging check

    const table = document.getElementById("testTable");
    const button = document.getElementById("startTestButton");
    let selectedRow = null;

    table.querySelectorAll("tbody td").forEach((row) => {
        row.addEventListener("click", function () {
            console.log("Row clicked:", this.dataset.test); // Debugging check

            // Remove 'selected' class from previous row
            if (selectedRow) {
                selectedRow.classList.remove("selected");
                selectedRow.removeAttribute("style"); // Remove any Bootstrap applied styles
            }

            // Add 'selected' class to clicked row
            this.classList.add("selected");
            selectedRow = this;

            // Enable button
            button.removeAttribute("disabled");
        });
    });
});
