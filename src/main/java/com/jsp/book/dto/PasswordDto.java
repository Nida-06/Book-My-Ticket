package com.jsp.book.dto;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data
public class PasswordDto {

	@DecimalMin(value = "100000", message = "* Invalid OTP")
	@DecimalMax(value = "999999", message = "* Invalid OTP")
	private Integer otp;

	@Pattern(
		regexp = "^.*(?=.{8,})(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z])(?=.*[@#$%^&+=]).*$",
		message = "* Select a Stronger Password"
	)
	private String password;

	@NotBlank(message = "* Email is Required")
	@Email(message = "* Enter Proper Email")
	private String email;

	public Integer getOtp() {
		return otp;
	}

	public void setOtp(Integer otp) {
		this.otp = otp;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}
	
}
