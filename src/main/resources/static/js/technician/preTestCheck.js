document.addEventListener("DOMContentLoaded", function() {
    const searchInput = document.getElementById("customerSearchInput");
    const searchDropdown = document.getElementById("customerSearchDropdown");
    const bikeInput = document.getElementById("bikeSearchInput");
    const bikeDropdown = document.getElementById("bikeSearchDropdown");
    const confirmButton = document.getElementById("confirmPreTestBtn");
    const checklistItems = document.querySelectorAll(".checklist-item");
    const hiddenBikeIdInput = document.getElementById("ebikeId");

    let customerBikes = [];
    let selectedBikeId = null;

    function adjustDropdownWidth(inputElement, dropdownElement) {
        dropdownElement.style.width = `${inputElement.offsetWidth}px`;
        dropdownElement.style.left = `${inputElement.offsetLeft}px`;
    }

    searchInput.addEventListener("input", function() {
        const query = searchInput.value.trim();
        console.log('Customer search input:', query);  // Log search input
        if (query.length > 0) {
            fetch(`/api/customer/${query}`)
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
                                searchDropdown.style.display = "none";

                                customerBikes = customer.bikes || [];
                                console.log('Customer bikes:', customerBikes);  // Log customer bikes
                                populateBikeDropdown();
                            });

                            searchDropdown.appendChild(item);
                        });
                        adjustDropdownWidth(searchInput, searchDropdown);
                        searchDropdown.style.display = "block";
                    } else {
                        searchDropdown.style.display = "none";
                    }
                })
                .catch(error => console.error('Error fetching customer data:', error));
        } else {
            searchDropdown.style.display = "none";
        }
    });

    function populateBikeDropdown() {
        bikeDropdown.innerHTML = "";

        if (customerBikes.length === 0) {
            bikeDropdown.style.display = "none";
            return;
        }

        customerBikes.forEach(bike => {
            const item = document.createElement("a");
            item.classList.add("dropdown-item");
            item.href = "#";
            item.textContent = `${bike.brand} ${bike.model}`;
            item.dataset.bikeId = bike.ebikeId;

            item.addEventListener("click", function() {
                bikeInput.value = `${bike.brand} ${bike.model}`;
                selectedBikeId = bike.ebikeId;
                hiddenBikeIdInput.value = selectedBikeId;
                console.log('Selected bike:', bike);  // Log selected bike
                bikeDropdown.style.display = "none";
                validateForm();
            });

            bikeDropdown.appendChild(item);
        });

        adjustDropdownWidth(bikeInput, bikeDropdown);
        bikeDropdown.style.display = "block";
    }

    bikeInput.addEventListener("focus", function() {
        if (customerBikes.length > 0) {
            populateBikeDropdown();
        }
    });

    document.addEventListener("click", function(event) {
        if (!searchInput.contains(event.target) && !searchDropdown.contains(event.target)) {
            searchDropdown.style.display = "none";
        }
        if (!bikeInput.contains(event.target) && !bikeDropdown.contains(event.target)) {
            bikeDropdown.style.display = "none";
        }
    });

    window.addEventListener("resize", function() {
        adjustDropdownWidth(searchInput, searchDropdown);
        adjustDropdownWidth(bikeInput, bikeDropdown);
    });

    function validateForm() {
        const allChecked = Array.from(checklistItems).every(checkbox => checkbox.checked);
        console.log('All checkboxes checked:', allChecked);  // Log if all checkboxes are checked
        console.log('Selected bike ID:', selectedBikeId);  // Log selected bike ID
        confirmButton.disabled = !(selectedBikeId && allChecked);  // Disable button if conditions aren't met
        console.log('Confirm button disabled:', confirmButton.disabled);  // Log button state
    }

    checklistItems.forEach(checkbox => {
        checkbox.addEventListener("change", validateForm);
    });

    // Initial validation to handle pre-filled values
    validateForm();
});
