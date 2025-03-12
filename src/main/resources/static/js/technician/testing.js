document.addEventListener("DOMContentLoaded", function () {
    const testRows = document.querySelectorAll(".status"); // Get all test status cells
    let currentTest = 0;
    let elapsedTime = 0;
    let interval;

    function startTimer() {
        interval = setInterval(() => {
            elapsedTime++;
            const minutes = String(Math.floor(elapsedTime / 60)).padStart(2, "0");
            const seconds = String(elapsedTime % 60).padStart(2, "0");
            document.getElementById("elapsedTime").innerText = `${minutes}:${seconds}`;
        }, 1000);
    }

    function runNextTest() {
        if (currentTest >= testRows.length) {
            clearInterval(interval); // Stop timer when all tests are done
            document.getElementById("actionButton").classList.remove("btn-danger");
            document.getElementById("actionButton").classList.add("btn-success");
            document.getElementById("actionButton").innerText = "Complete Test";
            document.getElementById("actionButton").onclick = completeTest;
            return;
        }

        // Start test with spinner
        testRows[currentTest].innerHTML = '<span class="spinner-border spinner-border-sm"></span>';

        setTimeout(() => {
            // Test completed, show ✔
            testRows[currentTest].innerHTML = "✔";
            currentTest++;
            runNextTest(); // Move to the next test
        }, 2000);
    }

    function completeTest() {
        alert("Test Completed! Sending data to server...");
        // Simulate an API call (Replace with actual API call)
        fetch("/test/complete", {
            method: "POST",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify({ status: "completed", time: elapsedTime })
        }).then(response => response.json())
            .then(data => alert("Test successfully completed!"))
            .catch(error => alert("Error completing test."));
    }

    startTimer();
    runNextTest();
});