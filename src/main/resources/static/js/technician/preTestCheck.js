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

document.addEventListener("DOMContentLoaded", function() {
    const checkboxes = document.querySelectorAll(".checklist-item");
    const inputs = document.querySelectorAll("input[type='text']");
    const confirmBtn = document.getElementById("confirmPreTestBtn");

    const searchInput = document.getElementById("customerSearchInput");
    const searchDropdown = document.getElementById("customerSearchDropdown");

    searchInput.addEventListener("input", function() {
        const query = searchInput.value.trim();
        if (query.length > 0) {
            fetch(`/api/customer/search/${query}`)
                .then(response => response.json())
                .then(data => {
                    searchDropdown.innerHTML = "";

                    if (data.length > 0) {
                        data.slice(0, 5).forEach(customer => {
                            const item = document.createElement("a");
                            item.classList.add("dropdown-item");
                            item.href = "#";
                            item.textContent = `${customer.firstName} ${customer.lastName}`;

                            item.addEventListener("click", function() {
                                searchInput.value = `${customer.firstName} ${customer.lastName}`;
                                // Optionally, you can autofill other fields here if needed
                                // For example:
                                // document.getElementById('addressField').value = customer.address;

                                searchDropdown.style.display = "none"; // Hide the dropdown after selection
                            });

                            searchDropdown.appendChild(item);
                        });
                        searchDropdown.style.display = "block"; // Show the dropdown
                    } else {
                        searchDropdown.style.display = "none"; // Hide the dropdown if no results
                    }
                })
                .catch(error => console.error('Error fetching customer data:', error));
        } else {
            searchDropdown.style.display = "none"; // Hide the dropdown if input is empty
        }
    });

    // Close the dropdown when clicking outside
    document.addEventListener("click", function(event) {
        if (!searchInput.contains(event.target) && !searchDropdown.contains(event.target)) {
            searchDropdown.style.display = "none";
        }
    });

    // Form validation
    function validateForm() {
        const allChecked = Array.from(checkboxes).every(cb => cb.checked);
        const allFilled = Array.from(inputs).every(input => input.value.trim() !== "");

        confirmBtn.disabled = !(allChecked && allFilled);
    }

    checkboxes.forEach(cb => cb.addEventListener("change", validateForm));
    inputs.forEach(input => input.addEventListener("input", validateForm));
});

document.addEventListener("DOMContentLoaded", function () {
    const searchInput = document.getElementById("customerSearchInput");
    const dropdown = document.getElementById("customerSearchDropdown");

    function adjustDropdownWidth() {
        dropdown.style.width = `${searchInput.offsetWidth}px`; // Match width exactly
        dropdown.style.left = `${searchInput.offsetLeft}px`; // Align left position
    }

    searchInput.addEventListener("input", adjustDropdownWidth);
    window.addEventListener("resize", adjustDropdownWidth); // Adjust if window resizes
});
