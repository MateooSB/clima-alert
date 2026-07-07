package ar.edu.utn.frba.dds.clima_alert.servicio;

import ar.edu.utn.frba.dds.clima_alert.cliente.ClienteApiClima;
import ar.edu.utn.frba.dds.clima_alert.dominio.Alerta;
import ar.edu.utn.frba.dds.clima_alert.dominio.RegistroClima;
import ar.edu.utn.frba.dds.clima_alert.dtos.RespuestaApiClima;
import ar.edu.utn.frba.dds.clima_alert.repositorio.RepositorioRegistroClimaMemoria;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class ServicioMeteorologico {

    private final ClienteApiClima clienteApiClima;
    private final RepositorioRegistroClimaMemoria repositorioMedicion;
    private final ServicioCorreo servicioCorreo;

    @Value("${api.clima.ciudad}")
    private String ciudadObjetivo;

    public ServicioMeteorologico(ClienteApiClima clienteApiClima, RepositorioRegistroClimaMemoria repositorioMedicion, ServicioCorreo servicioCorreo) {
        this.clienteApiClima = clienteApiClima;
        this.repositorioMedicion = repositorioMedicion;
        this.servicioCorreo = servicioCorreo;
    }

    public void consultarYAlmacenarClima() {
        try {
            System.out.println("Solicitando informacion climática para la ciudad de " + ciudadObjetivo + "...");
            RespuestaApiClima respuesta = clienteApiClima.solicitarClimaActual(ciudadObjetivo);
            
            if (respuesta != null && respuesta.getCurrent() != null) {
                RegistroClima nuevaMedicion = new RegistroClima(
                        LocalDateTime.now(),
                        respuesta.getCurrent().getTemp_c(),
                        respuesta.getCurrent().getHumidity(),
                        ciudadObjetivo
                    );
                repositorioMedicion.guardar(nuevaMedicion);
                System.out.println("Medición almacenada en el sistema: " + nuevaMedicion);
            }
        } catch (Exception e) {
            System.err.println("Se produjo un error al consultar el servicio meteorológico: " + e.getMessage());
        }
    }

    public void analizarMedicionesParaAlertar() {
        RegistroClima ultimaMedicion = repositorioMedicion.obtenerUltima();
        if (ultimaMedicion != null) {
            System.out.println("Analizando la última medición registrada: " + ultimaMedicion);
            
            // Para generar una alerta, la temperatura debe superar los 35 grados y la humedad el 60%
            if (ultimaMedicion.getTemperatura() > 35.0 && ultimaMedicion.getHumedad() > 60) {
                System.out.println("Condiciones extremas detectadas, procediendo a generar aviso climático.");
                Alerta alertaGenerada = new Alerta(
                        LocalDateTime.now(),
                        ultimaMedicion.getTemperatura(),
                        ultimaMedicion.getHumedad(),
                        "Peligro: Temperatura de " + ultimaMedicion.getTemperatura() + "°C y humedad superior al 60% en " + ultimaMedicion.getUbicacion()
                );
                
                servicioCorreo.enviarAvisoClimatico(alertaGenerada);
            } else {
                System.out.println("Las condiciones están dentro de parámetros normales. No se generarán avisos.");
            }
        } else {
            System.out.println("Todavía no se disponen de registros para analizar.");
        }
    }
}
