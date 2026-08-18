package com.jsp.book.dto;

import java.time.LocalDate;
import java.time.LocalTime;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class ShowDto {

	@NotNull(message = "* Show Date is Required")
	private LocalDate showDate;

	@NotNull(message = "* Start Time is Required")
	private LocalTime startTime;

	@NotNull(message = "* Movie is Required")
	private Long movieId;

	@NotNull(message = "* Ticket Price is Required")
	private Double ticketPrice;

	@NotNull(message = "* Screen is Required")
	private Long screenId;

	public LocalDate getShowDate() {
		return showDate;
	}

	public void setShowDate(LocalDate showDate) {
		this.showDate = showDate;
	}

	public LocalTime getStartTime() {
		return startTime;
	}

	public void setStartTime(LocalTime startTime) {
		this.startTime = startTime;
	}

	public Long getMovieId() {
		return movieId;
	}

	public void setMovieId(Long movieId) {
		this.movieId = movieId;
	}

	public Double getTicketPrice() {
		return ticketPrice;
	}

	public void setTicketPrice(Double ticketPrice) {
		this.ticketPrice = ticketPrice;
	}

	public Long getScreenId() {
		return screenId;
	}

	public void setScreenId(Long screenId) {
		this.screenId = screenId;
	}
}
