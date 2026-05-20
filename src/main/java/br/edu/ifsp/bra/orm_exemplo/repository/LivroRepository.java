package br.edu.ifsp.bra.orm_exemplo.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import br.edu.ifsp.bra.orm_exemplo.model.Livro;

@Repository
public interface LivroRepository extends CrudRepository<Livro, Long> {
}