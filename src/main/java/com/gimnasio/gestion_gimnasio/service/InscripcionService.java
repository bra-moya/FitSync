package com.gimnasio.gestion_gimnasio.service;

import com.gimnasio.gestion_gimnasio.model.Inscripcion;
import java.util.List;

public interface InscripcionService {
    List<Inscripcion> listarInscripciones();
    List<Inscripcion> listarInscripcionesPorUsuario(Long idUsuario);
    Inscripcion obtenerInscripcionPorId(Long id);
    // Registra la inscripcion de un cliente a una membresia y genera el pago inicial asociado.
    Inscripcion inscribirCliente(Long idUsuario, Long idMembresia, String metodoPago);
    void eliminarInscripcion(Long id);
}
