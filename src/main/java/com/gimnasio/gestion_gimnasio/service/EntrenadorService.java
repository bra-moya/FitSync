package com.gimnasio.gestion_gimnasio.service;

import com.gimnasio.gestion_gimnasio.model.Entrenador;
import java.util.List;

public interface EntrenadorService {
    List<Entrenador> listarEntrenadores();
    Entrenador guardarEntrenador(Entrenador entrenador);
    Entrenador obtenerEntrenadorPorId(Long id);
    void eliminarEntrenador(Long id);
}
