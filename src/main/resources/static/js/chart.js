document.addEventListener('DOMContentLoaded', () => {
    const dashboard = document.getElementById('admin-dashboard');
    if (!dashboard) return;

    const testsPerBenchData = JSON.parse(dashboard.getAttribute('data-testsPerBench'));
    const uptimeStats = JSON.parse(dashboard.getAttribute('data-uptimeStats'));


    const benchLabels = Object.keys(testsPerBenchData);
    const benchCounts = Object.values(testsPerBenchData);

    const uptimeLabels = Object.keys(uptimeStats);
    const uptimeCounts = Object.values(uptimeStats);

    const activityCtx = document.getElementById('activityChart').getContext('2d');
    new Chart(activityCtx, {
        type: 'bar',
        data: {
            labels: benchLabels,
            datasets: [{
                label: 'Activity %',
                data: benchCounts,
                backgroundColor: '#007bff'
            }]
        },
        options: {
            responsive: true,
            plugins: {
                title: {
                    display: true,
                    text: 'Test Bench Activity'
                }
            },
            scales: {
                y: {
                    beginAtZero: true
                }
            }
        }
    });

    const uptimeCtx = document.getElementById('uptimeChart').getContext('2d');
    new Chart(uptimeCtx, {
        type: 'doughnut',
        data: {
            labels: uptimeLabels,
            datasets: [{
                data: uptimeCounts,
                backgroundColor: ['#007bff', '#979292', '#ee0303', '#e9d74f']
            }]
        },
        options: {
            responsive: true,
            plugins: {
                title: {
                    display: true,
                    text: 'Uptime Status'
                }
            }
        }
    });
});