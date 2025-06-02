document.addEventListener("DOMContentLoaded", function () {
    const searchInput = document.getElementById("customerSearchInput");
    const searchDropdown = document.getElementById("customerSearchDropdown");
    const bikeInput = document.getElementById("bikeSearchInput");
    const bikeDropdown = document.getElementById("bikeSearchDropdown");
    const benchSearchInput = document.getElementById("benchSearchInput");
    const benchDropdown = document.getElementById("benchSearchDropdown");
    const confirmButton = document.getElementById("confirmPreTestBtn");
    const checklistItems = document.querySelectorAll(".checklist-item");
    const hiddenBikeIdInput = document.getElementById("ebikeId");
    const hiddenBenchIdInput = document.getElementById("testBenchId");
    const workshopId = document.body.dataset.workshopId;

    let customerBikes = [];
    let selectedBikeId = null;

    function adjustDropdownWidth(inputElement, dropdownElement) {
        const rect = inputElement.getBoundingClientRect();
        dropdownElement.style.width = `${rect.width}px`;
        dropdownElement.style.left = `${rect.left}px`;
    }

    function validateForm() {
        const allChecked = Array.from(checklistItems).every(checkbox => checkbox.checked);
        confirmButton.disabled = !(selectedBikeId && hiddenBenchIdInput.value && allChecked);
    }

    searchInput.addEventListener("input", function () {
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

                            item.addEventListener("click", function () {
                                searchInput.value = `${customer.firstName} ${customer.lastName}`;
                                searchDropdown.style.display = "none";
                                customerBikes = customer.bikes || [];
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

            item.addEventListener("click", function () {
                bikeInput.value = `${bike.brand} ${bike.model}`;
                selectedBikeId = bike.ebikeId;
                hiddenBikeIdInput.value = selectedBikeId;
                bikeDropdown.style.display = "none";
                validateForm();
            });

            bikeDropdown.appendChild(item);
        });

        adjustDropdownWidth(bikeInput, bikeDropdown);
        bikeDropdown.style.display = "block";
    }

    function populateBenchDropDown() {
        if (!workshopId) {
            console.error("No workshopId available");
            benchDropdown.style.display = "none";
            return;
        }

        fetch(`/api/testbenches/search?workshopId=${workshopId}`)
            .then(response => response.json())
            .then(data => {
                benchDropdown.innerHTML = "";

                if (data.length > 0) {
                    data.slice(0, 5).forEach(bench => {
                        const item = document.createElement("a");
                        item.classList.add("dropdown-item");
                        item.href = "#";
                        item.textContent = `${bench.workshopName} (SN: ${bench.serialNumber})`;
                        item.dataset.benchId = bench.serialNumber;

                        item.addEventListener("click", function (e) {
                            e.preventDefault();
                            benchSearchInput.value = `${bench.workshopName} (SN: ${bench.serialNumber})`;
                            hiddenBenchIdInput.value = bench.serialNumber;
                            benchDropdown.style.display = "none";
                            validateForm();
                        });

                        benchDropdown.appendChild(item);
                    });

                    adjustDropdownWidth(benchSearchInput, benchDropdown);
                    benchDropdown.style.display = "block";
                } else {
                    benchDropdown.style.display = "none";
                }
            })
            .catch(error => {
                console.error("Error fetching benches:", error);
                benchDropdown.style.display = "none";
            });
    }

    bikeInput.addEventListener("focus", function () {
        if (customerBikes.length > 0) {
            populateBikeDropdown();
        }
    });

    benchSearchInput.addEventListener("focus", populateBenchDropDown);

    checklistItems.forEach(checkbox => {
        checkbox.addEventListener("change", validateForm);
    });

    document.addEventListener("click", function (event) {
        if (!searchInput.contains(event.target) && !searchDropdown.contains(event.target)) {
            searchDropdown.style.display = "none";
        }
        if (!bikeInput.contains(event.target) && !bikeDropdown.contains(event.target)) {
            bikeDropdown.style.display = "none";
        }
        if (!benchSearchInput.contains(event.target) && !benchDropdown.contains(event.target)) {
            benchDropdown.style.display = "none";
        }
    });

    window.addEventListener("resize", function () {
        adjustDropdownWidth(searchInput, searchDropdown);
        adjustDropdownWidth(bikeInput, bikeDropdown);
        adjustDropdownWidth(benchSearchInput, benchDropdown);
    });

    checklistItems.forEach(checkbox => {
        checkbox.addEventListener("change", validateForm);
    });

    // Initial validation to handle pre-filled values
    validateForm();
});
