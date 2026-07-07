package ar.edu.utn.frba.dds.clima_alert.utils;

import java.util.concurrent.atomic.AtomicLong;

public class GeneradorId {
    private final AtomicLong contador = new AtomicLong(1);

    public Long obtenerSiguienteIdentificador() {
        return contador.getAndIncrement();
    }
}
