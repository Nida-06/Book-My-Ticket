package com.jsp.book.dto;

import org.springframework.web.multipart.MultipartFile;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class TheaterDto {

	@Size(min = 3, max = 50, message = "* Enter between 3 ~ 50 characters")
	private String name;

	@Size(min = 3, max = 200, message = "* Enter between 3 ~ 200 characters")
	private String address;

	@NotBlank(message = "* Location Link is Required")
	private String locationLink;

	@NotNull(message = "* Image is Required")
	private MultipartFile image;


	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getLocationLink() {
		return locationLink;
	}

	public void setLocationLink(String locationLink) {
		this.locationLink = locationLink;
	}

	public MultipartFile getImage() {
		return image;
	}

	public void setImage(MultipartFile image) {
		this.image = image;
	}

	public TheaterDto(@Size(min = 3, max = 50, message = "* Enter between 3 ~ 50 characters") String name,
			@Size(min = 3, max = 200, message = "* Enter between 3 ~ 200 characters") String address,
			@NotBlank(message = "* Location Link is Required") String locationLink,
			@NotNull(message = "* Image is Required") MultipartFile image) {
		super();
		this.name = name;
		this.address = address;
		this.locationLink = locationLink;
		this.image = image;
	}
	
	
}
