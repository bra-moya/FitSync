package com.gimnasio.gestion_gimnasio.repository;

import com.gimnasio.gestion_gimnasio.model.Inscripcion;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface InscripcionRepository extends JpaRepository<Inscripcion, Long> {
    List<Inscripcion> findByUsuario_IdUsuarioOrderByFechaInicioDesc(Long idUsuario);
}
