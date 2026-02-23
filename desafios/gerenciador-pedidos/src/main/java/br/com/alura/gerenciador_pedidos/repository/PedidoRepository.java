package br.com.alura.gerenciador_pedidos.repository;

import br.com.alura.gerenciador_pedidos.model.Pedido;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface PedidoRepository extends JpaRepository <Pedido, Long> {

    List<Pedido> findByDataEntregaIsNull();

    List<Pedido> findByDataEntregaIsNotNull();

    List<Pedido> findByDataCompraGreaterThan(LocalDate data);

    List<Pedido> findByDataCompraLessThan(LocalDate data);

    List<Pedido> findByDataCompraBetween(LocalDate dataInicial, LocalDate dataFinal);
}
