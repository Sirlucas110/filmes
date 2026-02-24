package com.api.filmes.controller;

import com.api.filmes.model.Filme;
import com.api.filmes.repository.FilmeRepository;
import com.api.filmes.service.FilmeService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/filmes")
public class FilmeController {

    @Autowired
    private FilmeRepository filmeRepository;

    @Autowired
    private FilmeService filmeService;

    @GetMapping
    public List<Filme> listar() {
        return filmeRepository.findAll();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ResponseEntity<Filme> criar(@Valid @RequestBody Filme filme) {
        Filme filmeCriado = filmeRepository.save(filme);
        return ResponseEntity.status(HttpStatus.CREATED).body(filmeCriado);
    }

    @DeleteMapping("/{codigo}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void remover(@PathVariable Long codigo) {
        filmeRepository.deleteById(codigo);
    }

    @PutMapping("/{codigo}")
    public Filme atualizar(@PathVariable Long codigo, @Valid @RequestBody Filme filme) {
        Filme filmeSalvo = filmeService.atualizar(codigo, filme);

        return this.filmeRepository.save(filmeSalvo);
    }

}
