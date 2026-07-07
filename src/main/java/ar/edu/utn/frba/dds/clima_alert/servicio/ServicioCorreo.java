package ar.edu.utn.frba.dds.clima_alert.servicio;

import ar.edu.utn.frba.dds.clima_alert.dominio.Alerta;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ServicioCorreo {

    private final JavaMailSender emailSender;

    @Value("${spring.mail.username}")
    private String emailRemitente;

    public ServicioCorreo(JavaMailSender emailSender) {
        this.emailSender = emailSender;
    }

    public void enviarAvisoClimatico(Alerta alerta) {
        List<String> destinatarios = List.of(
                "admin@clima.com",
                "emergencias@clima.com",
                "meteorologia@clima.com"
        );

        SimpleMailMessage mensaje = new SimpleMailMessage();
        mensaje.setFrom(emailRemitente);
        mensaje.setTo(destinatarios.toArray(new String[0]));
        mensaje.setSubject("Aviso Importante: Condiciones Meteorológicas Extremas Detectadas");
        mensaje.setText("Atención: el sistema ha registrado condiciones meteorológicas que superan los umbrales de seguridad.\n\n" +
                "Detalles de la medición:\n" +
                "Fecha de registro: " + alerta.getFecha() + "\n" +
                "Temperatura actual: " + alerta.getTemperatura() + "°C\n" +
                "Humedad relativa: " + alerta.getHumedad() + "%\n" +
                "Aviso del sistema: " + alerta.getMensaje() + "\n\n" +
                "Se recomienda iniciar el protocolo de precaución inmediatamente.");

        try {
            emailSender.send(mensaje);
            System.out.println("Aviso enviado con éxito a los siguientes correos: " + String.join(", ", destinatarios));
        } catch (Exception e) {
            System.err.println("Ocurrió un problema al intentar enviar el aviso climático: " + e.getMessage());
        }
    }
}
