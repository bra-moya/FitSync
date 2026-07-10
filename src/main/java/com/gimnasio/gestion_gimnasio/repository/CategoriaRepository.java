package com.gimnasio.gestion_gimnasio.repository;

import com.gimnasio.gestion_gimnasio.model.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CategoriaRepository extends JpaRepository<Categoria, Long> {
}
