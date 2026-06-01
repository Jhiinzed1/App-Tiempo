const searchBtn = document.getElementById('searchBtn');
const cityInput = document.getElementById('cityInput');

searchBtn.addEventListener('click', buscarClima);

cityInput.addEventListener('keypress', function (e) {
    if (e.key === 'Enter') {
        buscarClima();
    }
});

async function buscarClima() {
    const ciudad = cityInput.value.trim();
    if (!ciudad) {
        alert("Por Favor, escribe el nombre de una ciudad");
        return;
    }

    try {
        const respuesta = await fetch(`http://localhost:8080/api/clima/${ciudad}`);
        if (!respuesta.ok) {
            throw new Error(`No se pudo obtener el clima para esa ciudad. Verifica el nombre.`);
        }

        const datos = await respuesta.json();

        document.getElementById('cityName').innerText = datos.ciudad;
        document.getElementById('weatherDesc').innerText = datos.descripcion;
        document.getElementById('tempValue').innerText = Math.round(datos.temperatura);
        document.getElementById('feelsLikeValue').innerText = Math.round(datos.sensacionTermica);
        document.getElementById('humidityValue').innerText = datos.humedad;
        document.getElementById('windValue').innerText = Math.round(datos.velocidadViento);

    } catch (error) {
        console.error("Error en la peticion:", error);
        alert(error.message);
    }
}

// Buscar clima por defecto al cargar la página
window.addEventListener('DOMContentLoaded', () => {
    cityInput.value = "Bernal, AR";
    buscarClima();
});