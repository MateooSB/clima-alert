package ar.edu.utn.frba.dds.clima_alert.jobs;

import ar.edu.utn.frba.dds.clima_alert.servicio.ServicioMeteorologico;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class ProgramadorClima {

    private final ServicioMeteorologico servicioMeteorologico;

    public ProgramadorClima(ServicioMeteorologico servicioMeteorologico) {
        this.servicioMeteorologico = servicioMeteorologico;
    }

    @Scheduled(fixedRateString = "${programacion.medicion.frecuencia}")
    public void tareaRegistrarClima() {
        servicioMeteorologico.consultarYAlmacenarClima();
    }

    @Scheduled(fixedRateString = "${programacion.alerta.frecuencia}")
    public void tareaAnalizarAlertas() {
        servicioMeteorologico.analizarMedicionesParaAlertar();
    }
}
