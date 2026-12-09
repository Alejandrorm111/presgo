package com.presgo.backend.repository;

import com.presgo.backend.model.Estancia;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EstanciaRepository extends JpaRepository<Estancia, Long> {
    List<Estancia> findByObraId(Long obraId);
}
