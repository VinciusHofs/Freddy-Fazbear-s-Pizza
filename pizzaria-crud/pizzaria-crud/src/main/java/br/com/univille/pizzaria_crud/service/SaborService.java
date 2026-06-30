package br.com.univille.pizzaria_crud.service;

import br.com.univille.pizzaria_crud.model.Sabor;
import br.com.univille.pizzaria_crud.repository.SaborRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SaborService {

    @Autowired
    private SaborRepository repository;

    public List<Sabor> listarTodos() {
        return repository.findAll();
    }

    public Sabor salvar(Sabor sabor) {
        return repository.save(sabor);
    }

    public void excluir(Long id) {
        repository.deleteById(id);
    }

    public Sabor buscarPorId(Long id) {
        return repository.findById(id).orElse(null);
    }

    public long contarSabores() {
        return repository.count(); }

    public List<Sabor> buscarPorNome(String nome) {
        return repository.findByNomeContainingIgnoreCase(nome);
    }
}