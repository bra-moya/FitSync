package com.gimnasio.gestion_gimnasio.repository;

import com.gimnasio.gestion_gimnasio.model.Pago;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface PagoRepository extends JpaRepository<Pago, Long> {

    List<Pago> findByInscripcion_IdInscripcionOrderByFechaPagoDesc(Long idInscripcion);

    List<Pago> findAllByOrderByFechaPagoDesc();

    // Consulta JPQL: total de ingresos registrados por pagos de membresias.
    @Query("SELECT COALESCE(SUM(p.monto), 0) FROM Pago p")
    Double calcularTotalIngresos();
}
