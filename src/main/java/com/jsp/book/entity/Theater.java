package com.jsp.book.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import lombok.NoArgsConstructor;

@Entity
@NoArgsConstructor
public class Theater {

	@Id
	@GeneratedValue(generator = "tid")
	@SequenceGenerator(name = "tid", initialValue = 10001, allocationSize = 1)
	private Long id;

	@Column(nullable = false)
	private String name;

	@Column(nullable = false, length = 500)
	private String address;

	@Column(nullable = false, length = 500)
	private String locationLink;

	@Column(nullable = false)
	private String imageLocation;

	private Integer screenCount;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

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

	public String getImageLocation() {
		return imageLocation;
	}

	public void setImageLocation(String imageLocation) {
		this.imageLocation = imageLocation;
	}

	public Integer getScreenCount() {
		return screenCount;
	}

	public void setScreenCount(Integer screenCount) {
		this.screenCount = screenCount;
	}
	
}
