document.addEventListener("DOMContentLoaded", function () {
    const ctx = document.getElementById("testChart").getContext("2d");

    const intervalSelect = document.getElementById("interval");
    const measurementSelect = document.getElementById("measurements");
    const normalizedCheckbox = document.getElementById("normalized");

    let chart;

    function normalize(values) {
        const min = Math.min(...values);
        const max = Math.max(...values);
        return values.map(v => ((v - min) / (max - min)));
    }

    function groupByInterval(data, interval) {
        const grouped = [];
        let temp = [];

        for (let i = 0; i < data.length; i++) {
            temp.push(data[i]);

            if ((i + 1) % interval === 0 || i === data.length - 1) {
                const average = temp.reduce((acc, val) => {
                    Object.keys(val.values).forEach(k => {
                        acc[k] = (acc[k] || 0) + val.values[k];
                    });
                    return acc;
                }, {});

                Object.keys(average).forEach(k => average[k] /= temp.length);

                grouped.push({
                    timestamp: temp[0].timestamp,
                    values: average
                });

                temp = [];
            }
        }

        return grouped;
    }

    function renderChart(data) {
        if (chart) chart.destroy();

        const selectedMeasurements = Array.from(measurementSelect.selectedOptions).map(opt => opt.value);
        const interval = parseInt(intervalSelect.value);
        const normalized = normalizedCheckbox.checked;

        const groupedData = groupByInterval(data, interval);

        const labels = groupedData.map(d => new Date(d.timestamp).toLocaleTimeString());

        const datasets = selectedMeasurements.map((m, idx) => {
            let values = groupedData.map(d => d.values[m]);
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

    // Trigger chart rendering on input change
    [intervalSelect, measurementSelect, normalizedCheckbox].forEach(el =>
        el.addEventListener("change", () => renderChart(rawData))
    );

    // Initial render
    renderChart(rawData);
});
