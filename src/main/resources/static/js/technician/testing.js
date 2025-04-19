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
            const response = await fetch("/api/test", {
                method: "POST",
                headers: {
                    "Content-Type": "application/json",
                    "Accept": "application/json"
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
            console.error("Error:", error);
            alert("Error starting test: " + error.message);
            button.innerHTML = "Start Test";
            button.disabled = false;
        }
    });

    async function pollTestStatus(testId) {
        console.log("Polling test status...");

        const interval = setInterval(async () => {
            try {
                const response = await fetch(`/api/test/${testId}/status`, {
                    headers: { "Accept": "application/json" }
                });

                if (!response.ok) {
                    throw new Error("Failed to fetch test status");
                }

                const status = await response.text();
                console.log("Test status:", status);

                if (status === "COMPLETED") {
                    clearInterval(interval);
                    console.log("Test completed. Waiting before fetching report...");

                    // Introduce a delay (e.g., 10 seconds) before fetching the test report
                    setTimeout(async () => {
                        await fetchTestReport(testId);

                        const ebikeId = document.getElementById("bikeIdHolder").dataset.bikeid;

                        // Remove old button
                        button.remove();

                        // Create new "Complete Test" button
                        const completeButton = document.createElement("button");
                        completeButton.textContent = "Complete Test";
                        completeButton.className = "btn btn-success"; // Bootstrap styling if needed
                        completeButton.addEventListener("click", function () {
                            window.location.href = "/evaluation/" + ebikeId + "/2"; // Redirect
                        });

                        // Append the new button where the old one was
                        document.getElementById("buttonContainer").appendChild(completeButton);

                    }, 10000);  // 10-second delay before fetching the report
                }
            } catch (error) {
                console.error("Error fetching test status:", error);
            }
        }, 5000);
    }

    async function fetchTestReport(testId) {
        try {
            const response = await fetch(`/api/test/${testId}/report`, {
                headers: { "Accept": "application/json" }
            });

            if (!response.ok) {
                throw new Error("Failed to fetch test report");
            }

            const reportData = await response.text();
            console.log("Test report:", reportData);
            alert("Test completed! Report downloaded.");
        } catch (error) {
            console.error("Error fetching test report:", error);
        }
    }
});
