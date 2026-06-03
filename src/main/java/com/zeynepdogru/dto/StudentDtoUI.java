package com.zeynepdogru.dto;

import java.sql.Date;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class StudentDtoUI {

	@NotBlank(message = "İsim alanı boş geçilemez")
	@NotEmpty(message = "İsim alanı boş geçilemez")
	private String firstName;
	
	@Max(value=10, message = "10 karakterden fazla olamaz")
	@Min(value = 2, message = "2 karakterden az olamaz")
	@NotEmpty(message = "Boş olamaz")
	private String lastName;
	
    private Date birthofDate;
}
