package br.com.univille.pizzaria_crud.service;

import br.com.univille.pizzaria_crud.model.ItemPedido;
import br.com.univille.pizzaria_crud.repository.ItemPedidoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ItemPedidoService {

    @Autowired
    private ItemPedidoRepository repository;

    public List<ItemPedido> listarTodos() {
        return repository.findAll();
    }

    public ItemPedido salvar(ItemPedido cliente) {
        return repository.save(cliente);
    }

    public void excluir(Long id) {
        repository.deleteById(id);
    }

    public ItemPedido buscarPorId(Long id) {
        return repository.findById(id).orElse(null);
    }

    public List<Object[]> listarSaboresMaisVendidos() { return repository.listarSaboresMaisVendidos(); }

    public long contarItens() {
        return repository.count(); }

    public long maiorPedido() {

        return repository.findAll()
                .stream()
                .mapToLong(ItemPedido::getQuantidade)
                .max()
                .orElse(0);
    }

    public List<ItemPedido> buscarPorSabor(String nome) {
        return repository.findBySaborNomeContainingIgnoreCase(nome);
    }
}