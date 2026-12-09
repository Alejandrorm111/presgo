package com.presgo.backend.repository;

import com.presgo.backend.model.ConceptoPrecio;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ConceptoPrecioRepository extends JpaRepository<ConceptoPrecio, Long> {
    List<ConceptoPrecio> findByDescripcionContainingIgnoreCase(String texto);
    List<ConceptoPrecio> findByCategoria(String categoria);
}
