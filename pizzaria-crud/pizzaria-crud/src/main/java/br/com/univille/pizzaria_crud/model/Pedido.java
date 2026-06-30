package br.com.univille.pizzaria_crud.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Pedido {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate dataPedido;

    private String status;

    @ManyToOne
    @JoinColumn(name = "cliente_id")
    private Cliente cliente;

    @OneToMany(mappedBy = "pedido", cascade = CascadeType.ALL)
    private java.util.List<ItemPedido> itens;

    public double getTotalPedido() {

        if (itens == null || itens.isEmpty()) {
            return 0;
        }

        return itens.stream()
                .mapToDouble(item ->
                        item.getQuantidade() * item.getSabor().getPreco())
                .sum();
    }
}