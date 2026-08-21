package com.gimnasio.gestion_gimnasio.service;

import com.gimnasio.gestion_gimnasio.model.Pago;
import java.util.List;

public interface PagoService {
    List<Pago> listarPagos();
    List<Pago> listarPagosPorInscripcion(Long idInscripcion);
    // Registra un pago de renovacion sobre una inscripcion existente y extiende su fecha_fin.
    Pago registrarPagoRenovacion(Long idInscripcion, String metodoPago);
    Double calcularTotalIngresos();
}
