package com.gimnasio.gestion_gimnasio.service;

import com.gimnasio.gestion_gimnasio.model.Entrenador;
import com.gimnasio.gestion_gimnasio.repository.EntrenadorRepository;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class EntrenadorServiceImpl implements EntrenadorService {

    @Autowired
    private EntrenadorRepository entrenadorRepository;

    @Override
    public List<Entrenador> listarEntrenadores() {
        return entrenadorRepository.findAll();
    }

    @Override
    public Entrenador guardarEntrenador(Entrenador entrenador) {
        return entrenadorRepository.save(entrenador);
    }

    @Override
    public Entrenador obtenerEntrenadorPorId(Long id) {
        return entrenadorRepository.findById(id).orElse(null);
    }

    @Override
    public void eliminarEntrenador(Long id) {
        entrenadorRepository.deleteById(id);
    }
}
