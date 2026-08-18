package com.jsp.book.service;

import com.jsp.book.dto.TMDBMovie;
import com.jsp.book.dto.TMDBMovieResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.client.RestClientException;

import java.util.ArrayList;
import java.util.List;

@Service
public class TMDBService {

	private final RestTemplate restTemplate;
    private final String apiKey;

    public TMDBService(
            RestTemplate restTemplate,
            @Value("${tmdb.api.key}") String apiKey) {

        this.restTemplate = restTemplate;
        this.apiKey = apiKey;
    }

    private static final String TMDB_BASE_URL =
            "https://api.themoviedb.org/3";

    private static final String TMDB_IMAGE_BASE_URL =
            "https://image.tmdb.org/t/p/w500";
    public List<TMDBMovie> getPopularMovies() {
        if (apiKey == null || apiKey.isEmpty()) {
            // Return empty list if no API key
            return new ArrayList<>();
        }

        try {
            String url = TMDB_BASE_URL + "/movie/popular?api_key=" + apiKey + "&language=en-US&page=1";
            TMDBMovieResponse response = restTemplate.getForObject(url, TMDBMovieResponse.class);

            if (response != null && response.getResults() != null) {
                // Convert poster paths to full URLs
                response.getResults().forEach(movie -> {
                    if (movie.getPosterPath() != null && !movie.getPosterPath().isEmpty()) {
                        movie.setPosterPath(TMDB_IMAGE_BASE_URL + movie.getPosterPath());
                    }
                });
                return response.getResults();
            }
        } catch (RestClientException e) {
            // Log error and return empty list
            System.err.println("Error fetching movies from TMDB: " + e.getMessage());
        }

        return new ArrayList<>();
    }

    public List<TMDBMovie> getNowPlayingMovies() {
        if (apiKey == null || apiKey.isEmpty()) {
            return new ArrayList<>();
        }

        try {
            String url = TMDB_BASE_URL + "/movie/now_playing?api_key=" + apiKey + "&language=en-US&page=1";
            TMDBMovieResponse response = restTemplate.getForObject(url, TMDBMovieResponse.class);

            if (response != null && response.getResults() != null) {
                response.getResults().forEach(movie -> {
                    if (movie.getPosterPath() != null && !movie.getPosterPath().isEmpty()) {
                        movie.setPosterPath(TMDB_IMAGE_BASE_URL + movie.getPosterPath());
                    }
                });
                return response.getResults();
            }
        } catch (RestClientException e) {
            System.err.println("Error fetching now playing movies from TMDB: " + e.getMessage());
        }

        return new ArrayList<>();
    }
}