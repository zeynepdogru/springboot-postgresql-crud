package com.zeynepdogru.controller;

import java.util.List;

import com.zeynepdogru.entities.Student;
import com.zeynepdogru.dto.StudentDto;


public interface IStudentController {

	public StudentDto save(Student student);
	
	public List <StudentDto> getAllStudents();
	
	public StudentDto getStudentById(Integer id);
	
	public void deleteStudentById(Integer id);
	
	public void deleteAllStudents();
	
	public StudentDto updateStudentById( Student student,Integer id);
	
}
