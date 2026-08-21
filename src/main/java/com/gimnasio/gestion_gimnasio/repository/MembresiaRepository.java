package com.gimnasio.gestion_gimnasio.repository;

import com.gimnasio.gestion_gimnasio.model.Membresia;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MembresiaRepository extends JpaRepository<Membresia, Long> {
}
