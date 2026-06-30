package br.com.univille.pizzaria_crud.repository;

import br.com.univille.pizzaria_crud.model.Sabor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface SaborRepository extends JpaRepository<Sabor, Long> {
    List<Sabor> findByNomeContainingIgnoreCase(String nome);
}