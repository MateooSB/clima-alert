package ar.edu.utn.frba.dds.clima_alert.repositorio;

import ar.edu.utn.frba.dds.clima_alert.dominio.RegistroClima;
import ar.edu.utn.frba.dds.clima_alert.utils.GeneradorId;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class RepositorioRegistroClimaMemoria implements RepositorioRegistroClima {

    private final List<RegistroClima> registros = new ArrayList<>();
    private final GeneradorId generadorId = new GeneradorId();

    @Override
    public List<RegistroClima> obtenerTodos() {
        return new ArrayList<>(registros);
    }

    @Override
    public void guardar(RegistroClima registro) {
        registro.setId(generadorId.obtenerSiguienteIdentificador());
        registros.add(registro);
    }

    @Override
    public RegistroClima obtenerUltima() {
        if (registros.isEmpty()) {
            return null;
        }
        return registros.getLast();
    }
}
