package com.api.filmes.service;


import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Map;

@Service
public class ImageService {
    private final String API_KEY = "826eade5eb64244d3bdbf743df4c8a9b";
    private final String BASE_URL = "https://api.themoviedb.org/3/search/movie";

    public String buscarPoster(String titulo) {
        RestTemplate restTemplate = new RestTemplate();

        String url = BASE_URL +
                "?api_key=" + API_KEY +
                "&query=" + titulo +
                "&language=pt-BR";

        Map response = restTemplate.getForObject(url, Map.class);

        List results = (List) response.get("results");

        if (results != null && !results.isEmpty()) {
            Map filme = (Map) results.get(0);
            String backdropPath = (String) filme.get("backdrop_path");

            return "https://image.tmdb.org/t/p/w780" + backdropPath;
        }

        return null;
    }

}
