package br.edu.ifsp.bra.orm_exemplo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import br.edu.ifsp.bra.orm_exemplo.model.Livro;
import br.edu.ifsp.bra.orm_exemplo.repository.LivroRepository;

@RestController
@RequestMapping("/livros")
public class LivroController {

    @Autowired
    private LivroRepository livroRepository;

    @GetMapping
    public Iterable<Livro> listarTodos() {
        return livroRepository.findAll();
    }

    @PostMapping
    public Livro salvar(@RequestBody Livro livro) {
        return livroRepository.save(livro);
    }
}