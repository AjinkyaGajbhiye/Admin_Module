package com.demo.app.dto;

import java.time.LocalDate;

import javax.validation.constraints.Email;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Past;
import javax.validation.constraints.Pattern;
import javax.validation.constraints.Size;

import lombok.Data;

@Data
public class CaseWorkerRequestDto {
   
	 @NotBlank(message = "Full name is required")
	    @Size(min = 3, max = 100)
	    private String fullName;

	    @NotBlank(message = "Mobile number is required")
	    @Pattern(regexp = "^[6-9]\\d{9}$", message = "Invalid mobile number")
	    private String mobileNo;

	    @Email(message = "Invalid email format")
	    @NotBlank(message = "Email is required")
	    private String emailId;

	    @NotBlank(message = "Password is required")
	    @Size(min = 8, message = "Password must be minimum 8 characters")
	    private String password;

	    @Past(message = "Birth date must be in the past")
	    private LocalDate birthDate;

	    @Pattern(regexp = "Male|Female|Other", message = "Gender must be Male/Female/Other")
	    private String gender;

	    @Pattern(regexp = "\\d{9}", message = "SSN must be 9 digits")
	    private String ssnNo;
}
