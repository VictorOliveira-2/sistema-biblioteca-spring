package br.edu.ifsp.bra.orm_exemplo.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import br.edu.ifsp.bra.orm_exemplo.model.Categoria;

@Repository
public interface CategoriaRepository extends CrudRepository<Categoria, Long> {
}