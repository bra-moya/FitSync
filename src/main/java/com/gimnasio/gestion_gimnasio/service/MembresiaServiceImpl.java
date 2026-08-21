package com.gimnasio.gestion_gimnasio.service;

import com.gimnasio.gestion_gimnasio.model.Membresia;
import com.gimnasio.gestion_gimnasio.repository.MembresiaRepository;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class MembresiaServiceImpl implements MembresiaService {

    @Autowired
    private MembresiaRepository membresiaRepository;

    @Override
    public List<Membresia> listarMembresias() {
        return membresiaRepository.findAll();
    }

    @Override
    public Membresia guardarMembresia(Membresia membresia) {
        return membresiaRepository.save(membresia);
    }

    @Override
    public Membresia obtenerMembresiaPorId(Long id) {
        return membresiaRepository.findById(id).orElse(null);
    }

    @Override
    public void eliminarMembresia(Long id) {
        membresiaRepository.deleteById(id);
    }
}
