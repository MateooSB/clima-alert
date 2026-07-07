package ar.edu.utn.frba.dds.clima_alert.dominio;

import java.time.LocalDateTime;

public class RegistroClima {
    private Long id;
    private LocalDateTime fechaRegistro;
    private Double temperatura;
    private Integer humedad;
    private String ubicacion;

    public RegistroClima(LocalDateTime fechaRegistro, Double temperatura, Integer humedad, String ubicacion) {
        this.fechaRegistro = fechaRegistro;
        this.temperatura = temperatura;
        this.humedad = humedad;
        this.ubicacion = ubicacion;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDateTime getFechaRegistro() {
        return fechaRegistro;
    }

    public Double getTemperatura() {
        return temperatura;
    }

    public Integer getHumedad() {
        return humedad;
    }

    public String getUbicacion() {
        return ubicacion;
    }

    @Override
    public String toString() {
        return "RegistroClima{" +
                "id=" + id +
                ", fechaRegistro=" + fechaRegistro +
                ", temperatura=" + temperatura +
                ", humedad=" + humedad +
                ", ubicacion='" + ubicacion + '\'' +
                '}';
    }
}
