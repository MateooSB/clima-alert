package ar.edu.utn.frba.dds.clima_alert.cliente;

import ar.edu.utn.frba.dds.clima_alert.dtos.RespuestaApiClima;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class ClienteApiClima {

    private final RestTemplate restTemplate;
    
    @Value("${api.clima.endpoint}")
    private String endpointApi;
    
    @Value("${api.clima.token}")
    private String tokenApi;

    public ClienteApiClima(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public RespuestaApiClima solicitarClimaActual(String ciudad) {
        String url = endpointApi + "/current.json?key=" + tokenApi + "&q=" + ciudad;

        return restTemplate.getForObject(url, RespuestaApiClima.class);
    }
}
