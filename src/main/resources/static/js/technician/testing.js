import {token, header} from '../util/csrf.js'

document.addEventListener("DOMContentLoaded", function () {
    console.log("JS Loaded"); // Debugging check

    const table = document.getElementById("testTable");
    const button = document.getElementById("startTestButton");
    let selectedCell = null;
    let selectedTestType = null;

    // Handle cell selection
    table.querySelectorAll("tbody td").forEach((cell) => {
        cell.addEventListener("click", function () {
            console.log("Cell clicked:", this.dataset.test); // Debugging check

            if (selectedCell) {
                selectedCell.classList.remove("selected");
            }

            this.classList.add("selected");
            selectedCell = this;
            selectedTestType = this.dataset.test;

            // Enable the start button
            button.removeAttribute("disabled");
        });
    });

    // Handle start test button click
    button.addEventListener("click", async function () {
        if (!selectedTestType) {
            alert("Please select a test before starting.");
            return;
        }

        const testId = document.getElementById("testIdHolder").dataset.testid;

        console.log("Starting test:", selectedTestType, "Test ID:", testId);

        // Replace button text with a loading spinner
        button.innerHTML = `<span class="spinner-border spinner-border-sm" role="status" aria-hidden="true"></span> Running...`;
        button.disabled = true;

        try {
            const response = await fetch("/api/tests", {
                method: "POST",
                headers: {
                    "Content-Type": "application/json",
                    "Accept": "application/json",
                    [header]: token
                },
                body: JSON.stringify({ testId: testId, type: selectedTestType })
            });

            if (!response.ok) {
                throw new Error("Failed to start test");
            }

            const responseData = await response.json();
            const testIdResponse = responseData.id;
            console.log("Test started with ID:", testIdResponse);

            // Poll for test status
            await pollTestStatus(testId);

        } catch (error) {
            console.error("Error starting test:", error);

            button.textContent = "Test Failed";
            button.className = "btn btn-danger";
            button.disabled = false;

            button.addEventListener("click", () => {
                window.location.href = `/technician/bikes`;
            });
        }
    });

    async function pollTestStatus(testId) {
        console.log("Polling test status...");

        const interval = setInterval(async () => {
            try {
                const response = await fetch(`/api/tests/${testId}/status`, {
                    headers: { "Accept": "application/json",
                        [header]: token
                    }
                });

                if (!response.ok) {
                    console.error("Error retrieving test status", error);

                    button.textContent = "Test Failed";
                    button.className = "btn btn-danger";
                    button.disabled = false;

                    button.addEventListener("click", () => {
                        window.location.href = `/technician/bikes`;
                    });                }

                const data = await response.json();

                const status = data.status;
                const testReportId = data.testReportId;

                console.log("Test status:", status);
                console.log("Test Report ID:", testReportId);


                if (status === "COMPLETED") {
                    clearInterval(interval);
                    console.log("Test completed. Waiting before fetching report...");
                     await fetchTestReport(testId);

                        // Remove old button
                        button.remove();
                    const eBikeId = document.getElementById("eBikeIdHolder").dataset.ebikeid;


                    // Create new "Complete Test" button
                        const completeButton = document.createElement("button");
                        completeButton.textContent = "View Test";
                        completeButton.className = "btn btn-success";
                        completeButton.addEventListener("click", function () {
                            window.location.href = `/evaluation/report?eBikeId=${eBikeId}&testReportId=${testReportId}`;
                        });

                        // Append the new button where the old one was
                        document.getElementById("buttonContainer").appendChild(completeButton);

                    }

            } catch (error) {
                console.error("Error fetching test status:", error);

                clearInterval(interval);

                button.textContent = "Test Failed";
                button.className = "btn btn-danger";
                button.disabled = false;

                button.addEventListener("click", () => {
                    window.location.href = `/technician/bikes`;
                });
            }
        }, 5000);
    }

    async function fetchTestReport(testId) {
        try {
            const response = await fetch(`/api/tests/${testId}/report`, {
                headers: { "Accept": "application/json",
                    [header]: token
                }
            });

            if (!response.ok) {
                throw new Error("Failed to fetch test report");
            }

            const reportData = await response.text();
            console.log("Test report:", reportData);
        } catch (error) {
            console.error("Error fetching test report:", error);
        }
    }
});
