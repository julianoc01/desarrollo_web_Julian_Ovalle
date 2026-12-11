document.addEventListener("DOMContentLoaded", function() {

    fetch("/api/estadisticas-registros")
        .then(response => {
            if (!response.ok) {
                throw new Error("Error al obtener estadísticas");
            }
            return response.json();
        })
        .then(data => {

            const ctx = document.getElementById("graficoRegistros");

            new Chart(ctx, {
                type: "bar",

                data: {
                    labels: ["Activos", "Eliminados"],

                    datasets: [{
                        label: "Cantidad de registros",
                        data: [data.activos, data.eliminados],
                        backgroundColor: [
                            "rgba(75, 192, 120, 0.7)",
                            "rgba(255, 99, 132, 0.7)"
                        ],
                        borderWidth: 1
                    }]
                },

                options: {
                    responsive: true,
                    scales: {
                        y: {
                            beginAtZero: true,
                            ticks: {
                                precision: 0
                            }
                        }
                    }
                }
            });

        })
        .catch(error => {
            console.error("Error:", error);
        });

});