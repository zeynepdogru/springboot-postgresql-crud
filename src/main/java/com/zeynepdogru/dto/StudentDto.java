package com.zeynepdogru.dto;

import java.util.ArrayList;
import java.util.List;



import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class StudentDto {

	private String firstName;
	private String lastName;
	private List<CourseDto> courses = new ArrayList<>();
	private DepartmentDto department;
}
