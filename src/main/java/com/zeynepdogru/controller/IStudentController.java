package com.zeynepdogru.controller;

import java.util.List;

import com.zeynepdogru.entities.Student;


public interface IStudentController {

	public Student save(Student student);
	
	public List <Student> getAllStudents();
	
	public Student getStudentById(Integer id);
	
	public void deleteStudentById(Integer id);
	
	public Student updateStudentById( Student student,Integer id);
}
