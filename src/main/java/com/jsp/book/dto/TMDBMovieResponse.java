package com.jsp.book.dto;

import lombok.Data;
import java.util.List;

@Data
public class TMDBMovieResponse {
    private int page;
    private List<TMDBMovie> results;
    private int totalPages;
    private int totalResults;
}