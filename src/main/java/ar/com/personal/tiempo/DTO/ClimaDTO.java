package ar.com.personal.tiempo.DTO;

public class ClimaDTO {
    private String ciudad;
    private double temperatura;
    private double sensacionTermica;
    private double humedad;
    private double velocidadViento;
    private String descripcion;

    public ClimaDTO(String ciudad, double temperatura, double sensacionTermica, double humedad, double velocidadViento,
            String descripcion) {
        this.ciudad = ciudad;
        this.temperatura = temperatura;
        this.sensacionTermica = sensacionTermica;
        this.humedad = humedad;
        this.velocidadViento = velocidadViento;
        this.descripcion = descripcion;
    }

    public String getCiudad() {
        return ciudad;
    }

    public double getTemperatura() {
        return temperatura;
    }

    public double getSensacionTermica() {
        return sensacionTermica;
    }

    public double getHumedad() {
        return humedad;
    }

    public double getVelocidadViento() {
        return velocidadViento;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setCiudad(String ciudad) {
        this.ciudad = ciudad;
    }

    public void setTemperatura(double temperatura) {
        this.temperatura = temperatura;
    }

    public void setSensacionTermica(double sensacionTermica) {
        this.sensacionTermica = sensacionTermica;
    }

    public void setHumedad(double humedad) {
        this.humedad = humedad;
    }

    public void setVelocidadViento(double velocidadViento) {
        this.velocidadViento = velocidadViento;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

}
