package ar.edu.utn.frba.dds.clima_alert.dominio;

public class Notificacion {
    private String email;
    private Alerta alerta;

    public Notificacion(String email, Alerta alerta) {
        this.alerta = alerta;
        this.email = email;
    }

    public String getEmail() {
        return email;
    }

    public Alerta getAlerta() {
        return alerta;
    }
}
