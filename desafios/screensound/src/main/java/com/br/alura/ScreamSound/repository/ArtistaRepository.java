package com.br.alura.ScreamSound.repository;

import com.br.alura.ScreamSound.models.Artista;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ArtistaRepository extends JpaRepository <Artista, Long> {

    Optional<Artista> findByNomeIgnoreCase(String nomeArtista);

}
