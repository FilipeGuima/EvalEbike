document.addEventListener("DOMContentLoaded", function () {
    const ctx = document.getElementById("testChart").getContext("2d");

    const intervalSelect = document.getElementById("interval");
    const measurementContainer = document.getElementById("measurements"); // div with checkboxes
    const normalizedCheckbox = document.getElementById("normalized");

    let chart;

    function normalize(values) {
        const min = Math.min(...values);
        const max = Math.max(...values);
        if (max === min) return values.map(() => 0.5); // avoid divide by zero if all equal
        return values.map(v => ((v - min) / (max - min)));
    }

    function groupByInterval(data, intervalInSeconds) {
        if (!data.length) return [];

        const grouped = [];
        let groupStartTime = new Date(data[0].timestamp).getTime();
        let currentGroup = [];

        for (const entry of data) {
            const currentTime = new Date(entry.timestamp).getTime();

            if ((currentTime - groupStartTime) >= intervalInSeconds * 1000) {
                // Average the current group
                const average = currentGroup.reduce((acc, val) => {
                    for (const key in val.values) {
                        acc[key] = (acc[key] || 0) + val.values[key];
                    }
                    return acc;
                }, {});

                for (const key in average) {
                    average[key] /= currentGroup.length;
                }

                grouped.push({
                    timestamp: new Date(groupStartTime).toISOString(),
                    values: average
                });

                // Start new group
                groupStartTime = currentTime;
                currentGroup = [];
            }

            currentGroup.push(entry);
        }

        // Handle any remaining data
        if (currentGroup.length) {
            const average = currentGroup.reduce((acc, val) => {
                for (const key in val.values) {
                    acc[key] = (acc[key] || 0) + val.values[key];
                }
                return acc;
            }, {});

            for (const key in average) {
                average[key] /= currentGroup.length;
            }

            grouped.push({
                timestamp: new Date(groupStartTime).toISOString(),
                values: average
            });
        }

        return grouped;
    }


    function renderChart(data) {
        if (chart) chart.destroy();

        // Get all checked checkboxes inside #measurements div
        const selectedMeasurements = Array.from(
            measurementContainer.querySelectorAll("input[type='checkbox']:checked")
        ).map(cb => cb.value);

        if (selectedMeasurements.length === 0) {
            // If none selected, clear chart and return early
            ctx.clearRect(0, 0, ctx.canvas.width, ctx.canvas.height);
            return;
        }

        const interval = parseInt(intervalSelect.value);
        const normalized = normalizedCheckbox.checked;

        const groupedData = groupByInterval(data, interval);

        const labels = groupedData.map(d => new Date(d.timestamp).toLocaleTimeString());

        const datasets = selectedMeasurements.map((m, idx) => {
            let values = groupedData.map(d => d.values[m] ?? 0); // fallback to 0 if missing
            if (normalized) {
                values = normalize(values);
            }

            return {
                label: m,
                data: values,
                yAxisID: normalized ? 'y' : `y${idx}`,
                borderColor: `hsl(${(idx * 90) % 360}, 70%, 50%)`,
                backgroundColor: 'transparent',
                tension: 0.3
            };
        });

        const yAxes = normalized ? {
            y: {
                type: 'linear',
                position: 'left',
                title: {
                    display: true,
                    text: 'Normalized Value'
                }
            }
        } : Object.fromEntries(datasets.map((ds, i) => [
            `y${i}`,
            {
                type: 'linear',
                position: i % 2 === 0 ? 'left' : 'right',
                title: { display: true, text: ds.label },
                ticks: { beginAtZero: true }
            }
        ]));

        chart = new Chart(ctx, {
            type: 'line',
            data: { labels, datasets },
            options: {
                responsive: true,
                interaction: {
                    mode: 'index',
                    intersect: false
                },
                scales: yAxes,
                plugins: {
                    legend: { position: 'top' },
                    title: { display: true, text: 'Test Results Over Time' }
                }
            }
        });
    }

    // Attach event listeners
    intervalSelect.addEventListener("change", () => renderChart(rawData));
    normalizedCheckbox.addEventListener("change", () => renderChart(rawData));

    // Listen to changes on all checkboxes inside measurements div
    measurementContainer.querySelectorAll("input[type='checkbox']").forEach(cb => {
        cb.addEventListener("change", () => renderChart(rawData));
    });

    // Initial render
    renderChart(rawData);
});
