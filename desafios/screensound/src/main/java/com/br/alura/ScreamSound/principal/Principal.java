package com.br.alura.ScreamSound.principal;

import com.br.alura.ScreamSound.models.Artista;
import com.br.alura.ScreamSound.models.Musica;
import com.br.alura.ScreamSound.models.TipoArtista;
import com.br.alura.ScreamSound.repository.ArtistaRepository;
import com.br.alura.ScreamSound.repository.MusicaRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Scanner;
@Component
public class Principal {
    private final Scanner  leitura = new Scanner(System.in);

    private final ArtistaRepository artistaRepository;

    private final MusicaRepository musicaRepository;


    public Principal(ArtistaRepository artistaRepository, MusicaRepository musicaRepository) {
        this.artistaRepository = artistaRepository;
        this.musicaRepository = musicaRepository;

    }


    public void exibirMenu(){
        var opcao = -1;
        while (opcao!=0){
            String menu = """
                    
                    *** Screen Sound Músicas ***
                    
                    1 - Cadastrar artistas
                    2 - Cadastrar músicas
                    3 - Listar músicas
                    4 - Buscar músicas por artista
                    5 - Pesquisar dados sobre um artista
                    
                    0 - sair
                    """;

            System.out.println(menu);
            opcao = leitura.nextInt();
            leitura.nextLine();

            switch (opcao){
                case 1 -> cadastrarArtista();
                case 2 -> cadastrarMusica();
                case 3 -> listarMusicas();
                case 4 -> buscarPorArtista();
                case 5 -> pesquisarArtista();
                case 0 -> System.out.println("Saindo...");
                default -> System.out.println("Opcção inválida!");
            }
        }
    }

    private void cadastrarArtista() {
        var sair = "s";
        while(sair.equalsIgnoreCase("s")){
            System.out.println("Informe o nome desse artista: ");
            var nomeArtista = leitura.nextLine();

            System.out.println("Informe o tipo desse artista : (solo, dupla, banda)");
            TipoArtista tipoArtista = TipoArtista.valueOf(leitura.nextLine().toUpperCase());
            Artista artista = new Artista(nomeArtista, tipoArtista);
            artistaRepository.save(artista);

            System.out.println("Cadastrar outro artista? (S/N)");
            sair = leitura.nextLine();
        }

    }

    private void cadastrarMusica() {
        var sair = "s";
        while(sair.equalsIgnoreCase("s")) {


            artistaRepository.findAll().forEach(a -> System.out.println(" - " + a.getNome()));
            System.out.println("Selecione o artista compositor: ");
            var nomeArtista = leitura.nextLine();
            Artista artista = artistaRepository.findByNomeIgnoreCase(nomeArtista)
                    .orElseThrow(() -> new RuntimeException("Artista não encontrada"));
            System.out.println("Informe o título dessa música: ");
            var titulo = leitura.nextLine();

            Musica musica = new Musica(titulo, artista);
            musicaRepository.save(musica);

            System.out.println("Cadastrar outra música? (S/N)");
            sair = leitura.nextLine();
        }
    }

    private void listarMusicas() {
        System.out.println("Músicas: \n");
        musicaRepository.findAll().forEach(m -> System.out.println(" - " + m.getTitulo()));
    }

    private void buscarPorArtista() {
        artistaRepository.findAll().forEach(a -> System.out.println(" - " + a.getNome()));
        System.out.println("Selecione o artista compositor: ");
        var nomeArtista = leitura.nextLine();
        List<Musica> musicas = musicaRepository.musicaPorArtista(nomeArtista);
        musicas.forEach(m -> System.out.println(m.getTitulo()));

    }

    private void pesquisarArtista() {
        System.out.println("Digite o nome do artista:");
        String nomeArtista = leitura.nextLine();


    }

}
