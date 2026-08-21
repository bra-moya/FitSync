package com.gimnasio.gestion_gimnasio.service;

import com.gimnasio.gestion_gimnasio.model.Inscripcion;
import com.gimnasio.gestion_gimnasio.model.Membresia;
import com.gimnasio.gestion_gimnasio.model.Pago;
import com.gimnasio.gestion_gimnasio.model.Usuario;
import com.gimnasio.gestion_gimnasio.repository.InscripcionRepository;
import com.gimnasio.gestion_gimnasio.repository.MembresiaRepository;
import com.gimnasio.gestion_gimnasio.repository.PagoRepository;
import com.gimnasio.gestion_gimnasio.repository.UsuarioRepository;
import java.time.LocalDate;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class InscripcionServiceImpl implements InscripcionService {

    @Autowired
    private InscripcionRepository inscripcionRepository;

    @Autowired
    private PagoRepository pagoRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private MembresiaRepository membresiaRepository;

    @Override
    public List<Inscripcion> listarInscripciones() {
        return inscripcionRepository.findAll();
    }

    @Override
    public List<Inscripcion> listarInscripcionesPorUsuario(Long idUsuario) {
        return inscripcionRepository.findByUsuario_IdUsuarioOrderByFechaInicioDesc(idUsuario);
    }

    @Override
    public Inscripcion obtenerInscripcionPorId(Long id) {
        return inscripcionRepository.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public Inscripcion inscribirCliente(Long idUsuario, Long idMembresia, String metodoPago) {
        Usuario usuario = usuarioRepository.findById(idUsuario)
                .orElseThrow(() -> new IllegalArgumentException("Usuario no encontrado: " + idUsuario));
        Membresia membresia = membresiaRepository.findById(idMembresia)
                .orElseThrow(() -> new IllegalArgumentException("Membresia no encontrada: " + idMembresia));

        LocalDate hoy = LocalDate.now();
        LocalDate fin = hoy.plusDays(membresia.getDuracionDias());

        Inscripcion inscripcion = new Inscripcion(usuario, membresia, hoy, fin);
        inscripcion = inscripcionRepository.save(inscripcion);

        Pago pago = new Pago(inscripcion, membresia.getPrecio(), hoy, metodoPago);
        pagoRepository.save(pago);

        return inscripcion;
    }

    @Override
    public void eliminarInscripcion(Long id) {
        inscripcionRepository.deleteById(id);
    }
}
