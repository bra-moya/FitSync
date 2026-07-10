package com.gimnasio.gestion_gimnasio.repository;

import com.gimnasio.gestion_gimnasio.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductoRepository extends JpaRepository<Producto, Long> {
}
