package com.example.movie_database;

import java.util.Collections;
import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

@Service
public class MovieService {

    @Value("${tmdb.api.key}")
    private String apiKey;

    @Value("${tmdb.api.url}")
    private String apiUrl;

    private final RestTemplate restTemplate = new RestTemplate();

    public List<Movie> searchMovies(String movieName) {
        if (apiKey == null || apiKey.isBlank() || movieName == null || movieName.isBlank()) {
            return Collections.emptyList();
        }

        String url = UriComponentsBuilder.fromHttpUrl(apiUrl)
                .queryParam("query", movieName.trim())
                .queryParam("api_key", apiKey)
                .queryParam("language", "pt-BR")
                .toUriString();

        try {
            TmdbResponse response = restTemplate.getForObject(url, TmdbResponse.class);

            if (response != null && response.getResults() != null && !response.getResults().isEmpty()) {
                return response.getResults();
            }
        } catch (HttpClientErrorException e) {
            System.err.println("Erro ao buscar o filme: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("Erro inesperado: " + e.getMessage());
        }

        return Collections.emptyList();
    }

    public Movie searchMovie(String movieName) {
        List<Movie> movies = searchMovies(movieName);
        return movies.isEmpty() ? null : movies.get(0);
    }
}
