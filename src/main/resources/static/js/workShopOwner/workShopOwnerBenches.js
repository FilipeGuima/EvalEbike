import {token, header} from '../util/csrf.js'

document.addEventListener('DOMContentLoaded', function() {
    console.log("Script working");
    const addBenchForm = document.getElementById('formAddBench'); // Select the <form>
    addBenchForm.addEventListener('submit', addTestBench);

    const workshopSelected = document.getElementById('workshopNameOwner');
    const creationDateInput = document.getElementById('creationDateInput');
    const benchesContainer = document.getElementById('benchesContainer');

    async function addTestBench(event) {
        event.preventDefault();

        const response = await fetch("/api/testbenches", {
            method: "POST",
            headers: {
                "Accept": "application/json",
                "Content-Type": "application/json",
                [header]: token
            },
            body: JSON.stringify({
                creationDate: creationDateInput.value,
                workshopId: parseInt(workshopSelected.value)
            })
        });

        if (response.status === 201) {
            const createdTestBench = await response.json();
            addTestBenchToHtml(createdTestBench);
        } else {
            alert("Something went wrong!");
        }
    }

    function addTestBenchToHtml(bench) {
        const card = document.createElement("div");
        card.classList.add("col-md-12"); // match the structure
        card.innerHTML = `
        <div class="card mb-4">
            <div class="card-header">
                <h5>Test Bench #${bench.serialNumber}</h5>
            </div>
            <div class="card-body">
                <div class="row">
                    <div class="col-md-6">
                        <p><strong>Status:</strong> ${bench.benchStatus}</p>
                        <p><strong>Creation Date:</strong> ${bench.creationDate}</p>
                        <p><strong>Workshop:</strong> ${bench.workshop.name}</p>
                    </div>
                    <div class="col-md-6">
                        <p><strong>Number of Tests:</strong> ${bench.testReports ? bench.testReports.length : 0}</p>
                    </div>
                </div>
            </div>
        </div>
    `;
        benchesContainer.prepend(card);
    }

});