package br.com.alura.gerenciador_pedidos.repository;

import br.com.alura.gerenciador_pedidos.model.Categoria;
import br.com.alura.gerenciador_pedidos.model.Produto;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ProdutoRepository extends JpaRepository <Produto, Long> {

    List<Produto> findByNomeEquals(String nome);

    List<Produto> findByCategoriaNomeIgnoreCase(String categoriaNome);

    Optional<Produto> findByNomeIgnoreCase(String nomeProduto);

    List<Produto> findByPrecoGreaterThan(double valor);

    List<Produto> findByPrecoLessThan(double valor);

    List<Produto> findByNomeContainingIgnoreCase(String nome);

    List<Produto> findByCategoriaNomeIgnoreCaseOrderByPrecoAsc(String nomeCategoria);

    List<Produto> findByCategoriaNomeIgnoreCaseOrderByPrecoDesc(String nomeCategoria);

    Long countByCategoriaNomeIgnoreCase(String nomeCategoria);

    Long countByCategoriaNomeIgnoreCaseAndPrecoGreaterThan(String nomeCategoria, Double valor);

    List<Produto> findByPrecoLessThanOrNomeContainingIgnoreCase(Double preco, String trecho);

    List<Produto> findTop3ByOrderByPrecoDesc();

    List<Produto> findTop5ByCategoriaNomeIgnoreCaseOrderByPrecoAsc(String categoria);
}
