package ar.com.personal.tiempo.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import ar.com.personal.tiempo.DTO.ClimaDTO;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;

@Service
public class WeatherService {

    @Value("${weather.api.url}")
    private String apiUrl;

    @Value("${weather.api.key}")
    private String apiKey;

    private final RestTemplate restTemplate = new RestTemplate();

    private final ObjectMapper objectMapper = new ObjectMapper();

    public ClimaDTO obtenerClimaPorCiudad(String ciudad) {
        String geoUrl = "https://api.openweathermap.org/geo/1.0/direct?q={ciudad}&limit=1&appid={apiKey}";

        try {
            String geoResponse = restTemplate.getForObject(geoUrl, String.class, ciudad, apiKey);
            JsonNode geoRoot = objectMapper.readTree(geoResponse);

            double lat = 0;
            double lon = 0;
            String nombreCiudad = ciudad;
            boolean geoFound = false;

            if (geoRoot.isArray() && geoRoot.size() > 0) {
                JsonNode firstResult = geoRoot.get(0);
                lat = firstResult.path("lat").asDouble();
                lon = firstResult.path("lon").asDouble();

                String localName = firstResult.path("name").asText();
                String country = firstResult.path("country").asText();
                nombreCiudad = localName + ", " + country;
                geoFound = true;
            }

            String respuestaRaw;
            if (geoFound) {
                String weatherUrl = "https://api.openweathermap.org/data/2.5/weather?lat={lat}&lon={lon}&appid={apiKey}&units=metric&lang=es";
                respuestaRaw = restTemplate.getForObject(weatherUrl, String.class, lat, lon, apiKey);
            } else {
                String weatherUrl = apiUrl + "?q={ciudad}&appid={apiKey}&units=metric&lang=es";
                respuestaRaw = restTemplate.getForObject(weatherUrl, String.class, ciudad, apiKey);
            }

            JsonNode root = objectMapper.readTree(respuestaRaw);

            if (!geoFound) {
                nombreCiudad = root.path("name").asText();
                String country = root.path("sys").path("country").asText();
                if (country != null && !country.isEmpty()) {
                    nombreCiudad += ", " + country;
                }
            }

            double temperatura = root.path("main").path("temp").asDouble();

            double sensacionTermica = root.path("main").path("feels_like").asDouble();

            double humedad = root.path("main").path("humidity").asDouble();

            double velocidadViento = root.path("wind").path("speed").asDouble();

            String descripcion = root.path("weather").get(0).path("description").asText();

            return new ClimaDTO(nombreCiudad, temperatura, sensacionTermica, humedad, velocidadViento, descripcion);

        } catch (Exception e) {
            throw new RuntimeException("Error al obtener el clima: " + e.getMessage());
        }
    }
}
