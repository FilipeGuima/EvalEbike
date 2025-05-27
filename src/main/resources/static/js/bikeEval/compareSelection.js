document.addEventListener("DOMContentLoaded", function () {
    const searchInput = document.getElementById("customerSearchInput");
    const searchDropdown = document.getElementById("customerSearchDropdown");
    const bikeInput = document.getElementById("bikeSearchInput");
    const bikeDropdown = document.getElementById("bikeSearchDropdown");
    const testInput = document.getElementById("TestSearchInput");
    const testDropdown = document.getElementById("testSearchDropdown");
    const hiddenBikeIdInput = document.getElementById("ebikeId");
    const compareButton = document.getElementById("compareButton");
    const eBikeId1 = document.getElementById("eBike1").value;

    let customerBikes = [];
    let testReports = [];
    let selectedBikeId = null;
    let selectedTestReportId2 = null;

    function adjustDropdownWidth(inputElement, dropdownElement) {
        dropdownElement.style.width = `${inputElement.offsetWidth}px`;
        dropdownElement.style.left = `${inputElement.offsetLeft}px`;
    }

    function validateCompareButton() {
        const customerFilled = searchInput.value.trim() !== "";
        const bikeFilled = bikeInput.value.trim() !== "";
        const testFilled = testInput.value.trim() !== "";
        compareButton.disabled = !(customerFilled && bikeFilled && testFilled);
    }

    searchInput.addEventListener("input", function () {
        const query = searchInput.value.trim();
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
                                validateCompareButton();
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
                fetchTestReports(selectedBikeId);
                validateCompareButton();
            });

            bikeDropdown.appendChild(item);
        });

        adjustDropdownWidth(bikeInput, bikeDropdown);
        bikeDropdown.style.display = "block";
    }

    function fetchTestReports(bikeId) {
        fetch(`/api/ebikes/${bikeId}/reports`)
            .then(response => response.json())
            .then(data => {
                testReports = data;
                populateTestDropdown();
            })
            .catch(error => {
                console.error('Error fetching test reports:', error);
                testReports = [];
                testDropdown.style.display = "none";
            });
    }

    function populateTestDropdown() {
        testDropdown.innerHTML = "";

        if (testReports.length === 0) {
            testDropdown.style.display = "none";
            return;
        }

        testReports.forEach(report => {
            const item = document.createElement("a");
            item.classList.add("dropdown-item");
            item.href = "#";
            item.textContent = `Report ${report.id} - ${report.date} - ${report.type}`;
            item.dataset.reportId = report.id;

            item.addEventListener("click", function () {
                testInput.value = `Report ${report.id} - ${report.date} - ${report.type}`;
                selectedTestReportId2 = report.id;
                testDropdown.style.display = "none";
                validateCompareButton();
            });

            testDropdown.appendChild(item);
        });

        adjustDropdownWidth(testInput, testDropdown);
        testDropdown.style.display = "block";
    }

    bikeInput.addEventListener("focus", function () {
        if (customerBikes.length > 0) {
            populateBikeDropdown();
        }
    });

    testInput.addEventListener("focus", function () {
        if (testReports.length > 0) {
            populateTestDropdown();
        }
    });

    document.addEventListener("click", function (event) {
        if (!searchInput.contains(event.target) && !searchDropdown.contains(event.target)) {
            searchDropdown.style.display = "none";
        }
        if (!bikeInput.contains(event.target) && !bikeDropdown.contains(event.target)) {
            bikeDropdown.style.display = "none";
        }
        if (!testInput.contains(event.target) && !testDropdown.contains(event.target)) {
            testDropdown.style.display = "none";
        }
    });

    window.addEventListener("resize", function () {
        adjustDropdownWidth(searchInput, searchDropdown);
        adjustDropdownWidth(bikeInput, bikeDropdown);
        adjustDropdownWidth(testInput, testDropdown);
    });

    // Re-validate button on input
    searchInput.addEventListener("input", validateCompareButton);
    bikeInput.addEventListener("input", validateCompareButton);
    testInput.addEventListener("input", validateCompareButton);

    // 🚀 Redirection logic on compare click
    compareButton.addEventListener("click", function () {
        const testReportId1 = document.getElementById("testReportId1").value;
        const testReportId2 = selectedTestReportId2;

        if (testReportId1 && testReportId2) {
            const url = `/evaluation/comparison/report?eBikeId1=${eBikeId1}&testReportId1=${testReportId1}&eBikeId2=${selectedBikeId}&testReportId2=${testReportId2}`;
            window.location.href = url;
        }
    });
});
