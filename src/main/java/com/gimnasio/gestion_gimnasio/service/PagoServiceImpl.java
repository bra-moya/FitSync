package com.gimnasio.gestion_gimnasio.service;

import com.gimnasio.gestion_gimnasio.model.Inscripcion;
import com.gimnasio.gestion_gimnasio.model.Pago;
import com.gimnasio.gestion_gimnasio.repository.InscripcionRepository;
import com.gimnasio.gestion_gimnasio.repository.PagoRepository;
import java.time.LocalDate;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class PagoServiceImpl implements PagoService {

    @Autowired
    private PagoRepository pagoRepository;

    @Autowired
    private InscripcionRepository inscripcionRepository;

    @Override
    public List<Pago> listarPagos() {
        return pagoRepository.findAllByOrderByFechaPagoDesc();
    }

    @Override
    public List<Pago> listarPagosPorInscripcion(Long idInscripcion) {
        return pagoRepository.findByInscripcion_IdInscripcionOrderByFechaPagoDesc(idInscripcion);
    }

    @Override
    @Transactional
    public Pago registrarPagoRenovacion(Long idInscripcion, String metodoPago) {
        Inscripcion inscripcion = inscripcionRepository.findById(idInscripcion)
                .orElseThrow(() -> new IllegalArgumentException("Inscripcion no encontrada: " + idInscripcion));

        LocalDate hoy = LocalDate.now();
        Pago pago = new Pago(inscripcion, inscripcion.getMembresia().getPrecio(), hoy, metodoPago);
        pagoRepository.save(pago);

        // La renovacion extiende la vigencia de la membresia y reactiva la inscripcion.
        inscripcion.setFechaFin(inscripcion.getFechaFin().plusDays(inscripcion.getMembresia().getDuracionDias()));
        inscripcion.setEstado("ACTIVA");
        inscripcionRepository.save(inscripcion);

        return pago;
    }

    @Override
    public Double calcularTotalIngresos() {
        return pagoRepository.calcularTotalIngresos();
    }
}
