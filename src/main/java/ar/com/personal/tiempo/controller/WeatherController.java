package ar.com.personal.tiempo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import ar.com.personal.tiempo.DTO.ClimaDTO;
import ar.com.personal.tiempo.service.WeatherService;

@RestController
@RequestMapping("/api/clima")
@CrossOrigin(origins = "*")
public class WeatherController {

    @Autowired
    private WeatherService weatherService;

    @GetMapping("/{ciudad}")
    public ClimaDTO obtenerClima(@PathVariable String ciudad) {
        return weatherService.obtenerClimaPorCiudad(ciudad);
    }
}
