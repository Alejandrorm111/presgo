package com.presgo.backend.repository;

import com.presgo.backend.model.Partida;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PartidaRepository extends JpaRepository<Partida, Long> {
    List<Partida> findByCapituloId(Long capituloId);
}
