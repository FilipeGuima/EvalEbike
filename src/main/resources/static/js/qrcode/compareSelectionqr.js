document.addEventListener('DOMContentLoaded', () => {
    const bikeSearchInput = document.getElementById('bikeSearchInput');
    const bikeSearchDropdown = document.getElementById('bikeSearchDropdown');
    const ebikeId2Input = document.getElementById('ebikeId2');
    const bikeSelectionStatus = document.getElementById('bikeSelectionStatus');

    const TestSearchInput = document.getElementById('TestSearchInput');
    const testSearchDropdown = document.getElementById('testSearchDropdown');
    const testReportId2Input = document.getElementById('testReportId2');
    const report2StatusDiv = document.getElementById('report2Status');

    const compareButton = document.getElementById('compareButton');
    const compareGraphButton = document.getElementById('compareGraphButton');

    const eBikeId1 = document.getElementById('eBike1').value;
    const testReportId1 = document.getElementById('testReportId1').value;

    let selectedEbikeId2 = null;
    let selectedTestReportId2 = null;

    // --- Helper Functions ---

    const updateButtonStates = () => {
        if (selectedEbikeId2 && selectedTestReportId2) {
            compareButton.disabled = false;
            compareGraphButton.disabled = false;
        } else {
            compareButton.disabled = true;
            compareGraphButton.disabled = true;
        }
    };

    const resetReport2Selection = () => {
        selectedTestReportId2 = null;
        testReportId2Input.value = '';
        TestSearchInput.value = '';
        report2StatusDiv.textContent = '';
        report2StatusDiv.className = 'form-text';
        testSearchDropdown.style.display = 'none';
        updateButtonStates();
    };

    const resetBike2Selection = () => {
        selectedEbikeId2 = null;
        ebikeId2Input.value = '';
        bikeSearchInput.value = '';
        bikeSelectionStatus.textContent = '';
        bikeSelectionStatus.className = 'form-text';
        bikeSearchDropdown.style.display = 'none';
        TestSearchInput.disabled = true; // Disable report search until bike is selected
        resetReport2Selection();
    };

    // --- Bike Search and Selection Logic ---

    bikeSearchInput.addEventListener('input', async () => {
        const query = bikeSearchInput.value.trim();
        bikeSearchDropdown.innerHTML = ''; // Clear previous results
        bikeSearchDropdown.style.display = 'none';
        resetBike2Selection(); // Reset everything if typing again

        if (query.length < 2) { // Require at least 2 characters for search
            return;
        }

        try {
            // Public API for bike search - MAKE SURE THIS IS PERMITALL()
            const response = await fetch(`/api/public/ebikes/search?query=${encodeURIComponent(query)}`);
            if (response.ok) {
                const bikes = await response.json();
                if (bikes.length > 0) {
                    bikes.forEach(bike => {
                        const div = document.createElement('div');
                        div.className = 'dropdown-item';
                        div.textContent = `${bike.ebikeModel.brand} ${bike.ebikeModel.model} (Frame: ${bike.chassisNumber})`;
                        div.dataset.ebikeId = bike.ebikeId;
                        div.addEventListener('click', () => {
                            bikeSearchInput.value = div.textContent;
                            selectedEbikeId2 = bike.ebikeId;
                            ebikeId2Input.value = bike.ebikeId;
                            bikeSelectionStatus.textContent = `Bike selected: ${bike.ebikeModel.brand} ${bike.ebikeModel.model}`;
                            bikeSelectionStatus.classList.add('text-success');
                            bikeSearchDropdown.style.display = 'none';
                            TestSearchInput.disabled = false; // Enable report search
                            TestSearchInput.focus(); // Focus on the next input
                            updateButtonStates();
                        });
                        bikeSearchDropdown.appendChild(div);
                    });
                    bikeSearchDropdown.style.display = 'block';
                } else {
                    bikeSelectionStatus.textContent = 'No bikes found.';
                    bikeSelectionStatus.classList.add('text-warning');
                }
            } else {
                bikeSelectionStatus.textContent = 'Error searching bikes.';
                bikeSelectionStatus.classList.add('text-danger');
                console.error('Error fetching bikes:', response.statusText);
            }
        } catch (error) {
            bikeSelectionStatus.textContent = 'Network error during bike search.';
            bikeSelectionStatus.classList.add('text-danger');
            console.error('Fetch error for bikes:', error);
        }
    });

    // Close bike dropdown if clicking outside
    document.addEventListener('click', (event) => {
        if (!bikeSearchInput.contains(event.target) && !bikeSearchDropdown.contains(event.target)) {
            bikeSearchDropdown.style.display = 'none';
        }
    });

    // --- Test Report Search and Selection Logic ---

    TestSearchInput.addEventListener('input', async () => {
        const query = TestSearchInput.value.trim();
        testSearchDropdown.innerHTML = ''; // Clear previous results
        testSearchDropdown.style.display = 'none';
        resetReport2Selection(); // Reset report selection if typing again

        if (!selectedEbikeId2) {
            report2StatusDiv.textContent = 'Please select a bike first.';
            report2StatusDiv.classList.add('text-danger');
            return;
        }

        if (query.length < 1) { // Can allow 1 character or even 0 to show all for the bike
            return;
        }

        try {
            // Public API for test reports by eBikeId and query - MAKE SURE THIS IS PERMITALL()
            const response = await fetch(`/api/public/ebikes/${selectedEbikeId2}/reports/search?query=${encodeURIComponent(query)}`);
            if (response.ok) {
                const reports = await response.json();
                if (reports.length > 0) {
                    reports.forEach(report => {
                        // Prevent comparing the same report (Report 1 vs Report 2)
                        if (report.reportId === testReportId1) {
                            return; // Skip this report if it's Report 1
                        }

                        const div = document.createElement('div');
                        div.className = 'dropdown-item';
                        div.textContent = `ID: ${report.reportId}, Type: ${report.type}, Date: ${report.date}`;
                        div.dataset.testReportId = report.reportId;
                        div.addEventListener('click', () => {
                            TestSearchInput.value = div.textContent;
                            selectedTestReportId2 = report.reportId;
                            testReportId2Input.value = report.reportId;
                            report2StatusDiv.textContent = `Report selected: ID ${report.reportId}`;
                            report2StatusDiv.classList.add('text-success');
                            testSearchDropdown.style.display = 'none';
                            updateButtonStates();
                        });
                        testSearchDropdown.appendChild(div);
                    });
                    if (testSearchDropdown.children.length > 0) {
                        testSearchDropdown.style.display = 'block';
                    } else {
                        report2StatusDiv.textContent = 'No other reports found for this bike matching your search.';
                        report2StatusDiv.classList.add('text-warning');
                    }
                } else {
                    report2StatusDiv.textContent = 'No reports found for this bike matching your search.';
                    report2StatusDiv.classList.add('text-warning');
                }
            } else {
                report2StatusDiv.textContent = 'Error searching reports.';
                report2StatusDiv.classList.add('text-danger');
                console.error('Error fetching reports:', response.statusText);
            }
        } catch (error) {
            report2StatusDiv.textContent = 'Network error during report search.';
            report2StatusDiv.classList.add('text-danger');
            console.error('Fetch error for reports:', error);
        }
    });

    // Close test report dropdown if clicking outside
    document.addEventListener('click', (event) => {
        if (!TestSearchInput.contains(event.target) && !testSearchDropdown.contains(event.target)) {
            testSearchDropdown.style.display = 'none';
        }
    });


    // --- Compare Buttons Click Handlers ---

    compareButton.addEventListener('click', () => {
        if (selectedEbikeId2 && selectedTestReportId2) {
            window.location.href = `/public/comparison/report?eBikeId1=${eBikeId1}&testReportId1=${testReportId1}&eBikeId2=${selectedEbikeId2}&testReportId2=${selectedTestReportId2}`;
        } else {
            alert('Please select both a bike and a test report for comparison.');
        }
    });

    compareGraphButton.addEventListener('click', () => {
        if (selectedEbikeId2 && selectedTestReportId2) {
            window.location.href = `/public/comparison/graph?eBikeId1=${eBikeId1}&testReportId1=${testReportId1}&eBikeId2=${selectedEbikeId2}&testReportId2=${selectedTestReportId2}`;
        } else {
            alert('Please select both a bike and a test report for comparison.');
        }
    });

    // Initial state setup
    TestSearchInput.disabled = true; // Disable report search until a bike is chosen
    updateButtonStates();
});