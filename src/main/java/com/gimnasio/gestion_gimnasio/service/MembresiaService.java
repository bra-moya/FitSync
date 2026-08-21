package com.gimnasio.gestion_gimnasio.service;

import com.gimnasio.gestion_gimnasio.model.Membresia;
import java.util.List;

public interface MembresiaService {
    List<Membresia> listarMembresias();
    Membresia guardarMembresia(Membresia membresia);
    Membresia obtenerMembresiaPorId(Long id);
    void eliminarMembresia(Long id);
}
