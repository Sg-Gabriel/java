package com.br.alura.ScreamSound.repository;

import com.br.alura.ScreamSound.models.Musica;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface MusicaRepository extends JpaRepository <Musica, Long> {

    @Query("SELECT m FROM Artista a JOIN a.musicas m WHERE a.nome ILIKE :nomeArtista")
    List<Musica> musicaPorArtista(String nomeArtista);
}
