document.addEventListener("DOMContentLoaded", function () {
    const ctx = document.getElementById("testChart").getContext("2d");

    const intervalSelect = document.getElementById("interval");
    const measurementContainer = document.getElementById("measurements");
    const normalizedCheckbox = document.getElementById("normalized");
    const report1Toggle = document.getElementById("report1Toggle");
    const report2Toggle = document.getElementById("report2Toggle");

    let chart;

    function normalize(values) {
        const min = Math.min(...values);
        const max = Math.max(...values);
        if (max === min) return values.map(() => 0); // avoid division by zero
        return values.map(v => (v - min) / (max - min));
    }

    function groupByInterval(data, intervalInSeconds) {
        if (!data.length) return [];

        const grouped = [];
        let groupStartTime = new Date(data[0].timestamp).getTime();
        let currentGroup = [];

        for (const entry of data) {
            const currentTime = new Date(entry.timestamp).getTime();
            if ((currentTime - groupStartTime) >= intervalInSeconds * 1000) {
                const average = currentGroup.reduce((acc, val) => {
                    for (const key in val.values) {
                        acc[key] = (acc[key] || 0) + val.values[key];
                    }
                    return acc;
                }, {});
                for (const key in average) {
                    average[key] /= currentGroup.length;
                }
                grouped.push({ timestamp: new Date(groupStartTime).toISOString(), values: average });
                groupStartTime = currentTime;
                currentGroup = [];
            }
            currentGroup.push(entry);
        }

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
            grouped.push({ timestamp: new Date(groupStartTime).toISOString(), values: average });
        }

        return grouped;
    }

    function renderChart(data1, data2) {
        if (chart) chart.destroy();

        // Get all checked measurements checkboxes
        const checkedInputs = measurementContainer.querySelectorAll("input[type=checkbox]:checked");
        const selectedMeasurements = Array.from(checkedInputs).map(input => input.value);

        const interval = parseInt(intervalSelect.value);
        const normalized = normalizedCheckbox.checked;

        const grouped1 = groupByInterval(data1, interval);
        const grouped2 = groupByInterval(data2, interval);

        const labels = grouped1.length > grouped2.length
            ? grouped1.map(d => new Date(d.timestamp).toLocaleTimeString())
            : grouped2.map(d => new Date(d.timestamp).toLocaleTimeString());

        const datasets = [];

        selectedMeasurements.forEach((m, idx) => {
            if (report1Toggle.checked) {
                let values = grouped1.map(d => d.values[m] ?? 0);
                if (normalized) values = normalize(values);
                datasets.push({
                    label: `Report 1 - ${m}`,
                    data: values,
                    yAxisID: normalized ? 'y' : `y${datasets.length}`,
                    borderColor: `hsl(${(idx * 90) % 360}, 70%, 50%)`,
                    backgroundColor: 'transparent',
                    tension: 0.3
                });
            }
            if (report2Toggle.checked) {
                let values = grouped2.map(d => d.values[m] ?? 0);
                if (normalized) values = normalize(values);
                datasets.push({
                    label: `Report 2 - ${m}`,
                    data: values,
                    yAxisID: normalized ? 'y' : `y${datasets.length}`,
                    borderColor: `hsl(${(idx * 90 + 45) % 360}, 70%, 50%)`,
                    backgroundColor: 'transparent',
                    borderDash: [5, 5], // dashed line for visual distinction
                    tension: 0.3
                });
            }
        });

        const yAxes = normalized ? {
            y: {
                type: 'linear',
                position: 'left',
                title: { display: true, text: 'Normalized Value' }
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
                interaction: { mode: 'index', intersect: false },
                scales: yAxes,
                plugins: {
                    legend: { position: 'top' },
                    title: { display: true, text: 'Test Results Over Time' }
                }
            }
        });
    }

    // Re-render chart on controls change
    [intervalSelect, measurementContainer, normalizedCheckbox, report1Toggle, report2Toggle]
        .forEach(el => el.addEventListener("change", () =>
            renderChart(rawData1, rawData2)
        ));

    // Initial render
    renderChart(rawData1, rawData2);
});
