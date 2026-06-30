package br.com.univille.pizzaria_crud.repository;

import br.com.univille.pizzaria_crud.model.ItemPedido;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ItemPedidoRepository extends JpaRepository<ItemPedido, Long> {

    @Query("""
        SELECT i.sabor.nome, SUM(i.quantidade)
        FROM ItemPedido i
        GROUP BY i.sabor.nome
        ORDER BY SUM(i.quantidade) DESC
    """)
    List<Object[]> listarSaboresMaisVendidos();

    List<ItemPedido> findBySaborNomeContainingIgnoreCase(String nome);
}