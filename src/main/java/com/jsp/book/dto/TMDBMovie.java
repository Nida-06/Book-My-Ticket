package com.jsp.book.dto;

import lombok.Data;
import java.util.List;

@Data
public class TMDBMovie {
    private int id;
    private String title;
    private String overview;
    private String posterPath;
    private String releaseDate;
    private List<Integer> genreIds;
    private double voteAverage;
    private String backdropPath;
    private boolean adult;
    private String originalLanguage;
    private String originalTitle;
    private double popularity;
    private boolean video;
}