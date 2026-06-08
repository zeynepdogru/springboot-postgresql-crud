package com.zeynepdogru.dto;

import java.sql.Date;
import java.util.List;


import jakarta.validation.constraints.Size;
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
	
	@NotBlank(message = "Soyisim boş olamaz")
	@Size(min = 2, max = 10, message = "Soyisim 2 ile 10 karakter arasında olmalıdır")
	private String lastName;
	
    private Date birthofDate;
    
    private List<CourseDto> courses;
    private DepartmentDto department;
}
