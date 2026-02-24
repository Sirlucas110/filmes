package com.api.filmes.service
;

import com.api.filmes.model.Filme;
import com.api.filmes.repository.FilmeRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class FilmeService {

    @Autowired
    private FilmeRepository filmeRepository;


    public Filme atualizar(Long codigo, Filme filme) {
        Filme filmeSalvo = buscarPeloCodigo(codigo);

        BeanUtils.copyProperties(filme, filmeSalvo, "id");

        return this.filmeRepository.save(filmeSalvo);

    }

    private Filme buscarPeloCodigo(Long codigo) {
        return filmeRepository.findById(codigo).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Filme não encontrado"));

    }
}
