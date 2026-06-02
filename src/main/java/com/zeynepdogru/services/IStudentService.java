package com.zeynepdogru.services;

import java.util.List;

import com.zeynepdogru.dto.StudentDto;
import com.zeynepdogru.entities.Student;

public interface IStudentService {
	
	public StudentDto save(Student student);
	
	public List <StudentDto> getAllStudents();
	
	public StudentDto getStudentById(Integer id);
	
	public void deleteStudentById(Integer id);
	
	public void deleteAllStudents();
	
	public StudentDto updateStudentById(Student student, Integer id);

}
