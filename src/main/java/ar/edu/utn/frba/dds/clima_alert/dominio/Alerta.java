package ar.edu.utn.frba.dds.clima_alert.dominio;

import java.time.LocalDateTime;

public class Alerta {
    private LocalDateTime fecha;
    private Double temperatura;
    private Integer humedad;
    private String mensaje;

    public Alerta(LocalDateTime fecha, Double temperatura, Integer humedad, String mensaje) {
        this.fecha = fecha;
        this.temperatura = temperatura;
        this.humedad = humedad;
        this.mensaje = mensaje;
    }

    public LocalDateTime getFecha() {
        return fecha;
    }

    public Double getTemperatura() {
        return temperatura;
    }

    public Integer getHumedad() {
        return humedad;
    }

    public String getMensaje() {
        return mensaje;
    }
}
