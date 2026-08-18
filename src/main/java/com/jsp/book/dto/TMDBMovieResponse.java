package com.jsp.book.dto;

import lombok.Data;
import java.util.List;

@Data
public class TMDBMovieResponse {
    private int page;
    private List<TMDBMovie> results;
    private int totalPages;
    private int totalResults;
	public int getPage() {
		return page;
	}
	public void setPage(int page) {
		this.page = page;
	}
	public List<TMDBMovie> getResults() {
		return results;
	}
	public void setResults(List<TMDBMovie> results) {
		this.results = results;
	}
	public int getTotalPages() {
		return totalPages;
	}
	public void setTotalPages(int totalPages) {
		this.totalPages = totalPages;
	}
	public int getTotalResults() {
		return totalResults;
	}
	public void setTotalResults(int totalResults) {
		this.totalResults = totalResults;
	}
    
}