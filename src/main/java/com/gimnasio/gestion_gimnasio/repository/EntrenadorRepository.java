package com.gimnasio.gestion_gimnasio.repository;

import com.gimnasio.gestion_gimnasio.model.Entrenador;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EntrenadorRepository extends JpaRepository<Entrenador, Long> {
}
