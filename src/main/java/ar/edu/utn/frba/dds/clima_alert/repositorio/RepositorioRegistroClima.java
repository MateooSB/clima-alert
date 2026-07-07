package ar.edu.utn.frba.dds.clima_alert.repositorio;

import ar.edu.utn.frba.dds.clima_alert.dominio.RegistroClima;

import java.util.List;

public interface RepositorioRegistroClima {
     List<RegistroClima> obtenerTodos();
     void guardar(RegistroClima registro);
     RegistroClima obtenerUltima();
}
