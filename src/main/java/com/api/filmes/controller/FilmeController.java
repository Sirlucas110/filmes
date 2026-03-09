package com.api.filmes.controller;

import com.api.filmes.model.Filme;
import com.api.filmes.repository.FilmeRepository;
import com.api.filmes.service.FilmeService;
import com.api.filmes.service.ImageService;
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

    @Autowired
    private final ImageService imageService;

    public FilmeController(FilmeRepository filmeRepository, ImageService imageService) {
        this.filmeRepository = filmeRepository;
        this.imageService = imageService;
    }

    @GetMapping
    @CrossOrigin(origins = "*", allowedHeaders = "*")
    public List<Filme> listar() {
        return filmeRepository.findAll();
    }

    @PostMapping
    @CrossOrigin(origins = "*", allowedHeaders = "*")
    @ResponseStatus(HttpStatus.CREATED)
    public ResponseEntity<Filme> criar(@Valid @RequestBody Filme filme) {

        // 🔥 Busca o poster automaticamente
        String posterUrl = imageService.buscarPoster(filme.getTitulo());

        // Se encontrou imagem, salva no campo image
        if (posterUrl != null) {
            filme.setImage(posterUrl);
        }

        Filme filmeCriado = filmeRepository.save(filme);

        return ResponseEntity.status(HttpStatus.CREATED).body(filmeCriado);
    }

    @DeleteMapping("/{codigo}")
    @CrossOrigin(origins = "*", allowedHeaders = "*")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void remover(@PathVariable Long codigo) {
        filmeRepository.deleteById(codigo);
    }

    @PutMapping("/{codigo}")
    @CrossOrigin(origins = "*", allowedHeaders = "*")
    public Filme atualizar(@PathVariable Long codigo, @Valid @RequestBody Filme filme) {
        Filme filmeSalvo = filmeService.atualizar(codigo, filme);

        return this.filmeRepository.save(filmeSalvo);
    }

}
