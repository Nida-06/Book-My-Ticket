package com.jsp.book.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ScreenDto {

	@NotBlank(message = "* Screen Name is Required")
	private String name;

	@NotBlank(message = "* Screen Type is Required")
	private String type;

	@NotNull(message = "* Theater is Required")
	private Long theaterId;

	
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public Long getTheaterId() {
		return theaterId;
	}

	public void setTheaterId(Long theaterId) {
		this.theaterId = theaterId;
	}

	public ScreenDto(@NotBlank(message = "* Screen Name is Required") String name,
			@NotBlank(message = "* Screen Type is Required") String type,
			@NotNull(message = "* Theater is Required") Long theaterId) {
		super();
		this.name = name;
		this.type = type;
		this.theaterId = theaterId;
	}
	
	
}
