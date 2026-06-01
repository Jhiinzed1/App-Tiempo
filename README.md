# 🌤️ Panel de Control Climático (Weather Dashboard)

Una aplicación web moderna y minimalista para consultar el clima en tiempo real de cualquier ciudad del mundo. El proyecto está construido utilizando **Spring Boot** en el backend y una interfaz de usuario interactiva diseñada con **Tailwind CSS** y JavaScript vanilla en el frontend.

---

## 🚀 Características

- 🔍 **Búsqueda por ciudad**: Encuentra el clima de cualquier ciudad escribiendo su nombre (ej: `Bernal, AR`, `Buenos Aires`, `Madrid`).
- 📍 **Geolocalización precisa**: Consume la API de Geolocalización de OpenWeatherMap para obtener las coordenadas exactas de la ciudad ingresada.
- 📊 **Métricas clave**: Muestra:
  - Temperatura actual (en °C).
  - Sensación térmica.
  - Porcentaje de humedad.
  - Velocidad del viento (en km/h).
  - Descripción del estado del cielo en español.
- 🎨 **Diseño Premium**: Interfaz responsive con modo oscuro, tipografía moderna y bordes redondeados estilizados.
- 🔌 **API REST**: Backend desacoplado que expone un endpoint JSON simple y rápido para consultar el clima.

---

## 🛠️ Tecnologías Utilizadas

### Backend
- **Java 21**: Versión de soporte de largo plazo (LTS) utilizada.
- **Spring Boot 4.0.6**: Framework para levantar el servidor y manejar la API.
- **Spring Web / REST Template**: Para realizar peticiones HTTP externas de manera eficiente.
- **Jackson & Lombok**: Para el manejo de datos JSON y la reducción de código repetitivo (Boilerplate).
- **Maven**: Gestor de dependencias y construcción del proyecto.

### Frontend
- **HTML5 & Vanilla JavaScript**: Lógica del cliente interactiva usando `Fetch API` para llamadas asíncronas en tiempo real.
- **Tailwind CSS**: Estilizado moderno, responsivo y adaptativo.

### APIs Externas
- **OpenWeatherMap API**:
  - *Geocoding API* (para buscar coordenadas de las ciudades).
  - *Current Weather Data API* (para consultar los detalles climáticos).

---

## 📁 Estructura del Proyecto

```text
tiempo/
├── .gitignore                      # Archivos y carpetas excluidas de Git
├── pom.xml                         # Configuración y dependencias de Maven
├── package.json                    # Dependencias de npm (Tailwind CSS)
├── src/
│   ├── main/
│   │   ├── java/ar/com/personal/tiempo/
│   │   │   ├── DTO/
│   │   │   │   └── ClimaDTO.java   # Modelo de datos que se envía al frontend
│   │   │   ├── controller/
│   │   │   │   └── WeatherController.java # Controlador que expone el endpoint /api/clima/{ciudad}
│   │   │   ├── service/
│   │   │   │   └── WeatherService.java    # Lógica de consumo de APIs y mapeo de datos
│   │   │   └── TiempoApplication.java     # Clase principal de Spring Boot
│   │   └── resources/
│   │       ├── application.properties     # Configuración del servidor y credenciales de la API
│   │       └── static/                    # Archivos estáticos del frontend
│   │           ├── index.html             # Interfaz visual de usuario
│   │           └── app.js                 # Lógica JS para conectar frontend con el backend
```

---

## ⚙️ Configuración y Requisitos

### 1. Requisitos Previos
Asegúrate de tener instalado en tu sistema:
- **Java Development Kit (JDK) 21** o superior.
- **Maven** (opcional, ya que el proyecto incluye el wrapper `./mvnw`).

### 2. Clave de API de OpenWeatherMap
Para que la aplicación funcione correctamente, se requiere una clave de API (API Key) activa de [OpenWeatherMap](https://openweathermap.org/).
El proyecto tiene configurada una clave por defecto en `src/main/resources/application.properties`:

```properties
weather.api.key=TU_API_KEY_AQUÍ
```

> [!WARNING]
> **Recomendación de Seguridad:** Si planeas hacer este repositorio público en GitHub, es altamente recomendable no subir tu clave de API directamente en el código. En su lugar, utiliza variables de entorno o configura un archivo de propiedades local excluido en `.gitignore`.

---

## 🏃 Ejecución del Proyecto

### Levantar el Servidor Backend
Ubícate en la raíz del proyecto y ejecuta el siguiente comando en tu terminal para iniciar Spring Boot:

```bash
./mvnw spring-boot:run
```

Una vez que el servidor esté iniciado (por defecto en el puerto `8080`), puedes acceder de dos formas:

1. **Frontend**: Abre tu navegador e ingresa a `http://localhost:8080` para ver la interfaz interactiva.
2. **API REST**: Haz una petición GET en tu navegador o cliente REST (como Postman) a:
   `http://localhost:8080/api/clima/Bernal`

---

## 📄 Licencia

Este proyecto está bajo la licencia **ISC**.
