
const uptimeCtx = document.getElementById('uptimeChart').getContext('2d');
new Chart(uptimeCtx, {
    type: 'doughnut',
    data: {
        labels: ['Running', 'Malfunction'],
        datasets: [{
            data: [98, 2],
            backgroundColor: ['#007bff', '#000000']
        }]
    },
    options: {
        responsive: true,
    }
});

const activityCtx = document.getElementById('activityChart').getContext('2d');
new Chart(activityCtx, {
    type: 'bar',
    data: {
        labels: ['Fiets Doctor 1', 'Donkey Republic 2', 'Velo Bench 1', 'Cyclecure 1', 'De Fietshoek 1', 'E-bis 1', 'E-repare 2'],
        datasets: [{
            label: 'Activity %',
            data: [17.5, 11.2, 9.4, 8, 7.9, 6.1, 5.9],
            backgroundColor: '#007bff'
        }]
    },
    options: {
        responsive: true,
        scales: {
            y: {
                beginAtZero: true
            }
        }
    }
});