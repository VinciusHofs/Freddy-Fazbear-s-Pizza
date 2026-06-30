package br.com.univille.pizzaria_crud.service;

import br.com.univille.pizzaria_crud.model.Pedido;
import br.com.univille.pizzaria_crud.repository.PedidoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PedidoService {

    @Autowired
    private PedidoRepository repository;

    public List<Pedido> listarTodos(){
        return repository.findAll();
    }

    public Pedido salvar(Pedido pedido){
        return repository.save(pedido);
    }

    public Pedido buscarPorId(Long id){
        return repository.findById(id).orElse(null);
    }

    public void excluir(Long id){
        repository.deleteById(id); }

    public long contarPedidos() {
        return repository.count(); }

    public double faturamentoTotal() {

        return repository.findAll()
                .stream()
                .flatMap(p -> p.getItens().stream())
                .mapToDouble(i -> i.getQuantidade() * i.getSabor().getPreco())
                .sum();
    }

    public double ticketMedio() {

        if(repository.count() == 0){
            return 0;
        }

        return faturamentoTotal() / repository.count();
    }

    public List<Pedido> buscarPorCliente(String nome) {
        return repository.findByClienteNomeContainingIgnoreCase(nome);
    }

}