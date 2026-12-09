package com.presgo.backend.repository;

import com.presgo.backend.model.Capitulo;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CapituloRepository extends JpaRepository<Capitulo, Long> {
    List<Capitulo> findByPresupuestoIdOrderByOrdenAsc(Long presupuestoId);
}
