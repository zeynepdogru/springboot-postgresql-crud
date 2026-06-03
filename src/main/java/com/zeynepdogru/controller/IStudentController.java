package com.zeynepdogru.controller;

import java.util.List;


import com.zeynepdogru.dto.StudentDto;
import com.zeynepdogru.dto.StudentDtoUI;


public interface IStudentController {

	public StudentDto save(StudentDtoUI student);
	
	public List <StudentDto> getAllStudents();
	
	public StudentDto getStudentById(Integer id);
	
	public void deleteStudentById(Integer id);
	
	public void deleteAllStudents();
	
	public StudentDto updateStudentById( StudentDtoUI student,Integer id);
	
}
