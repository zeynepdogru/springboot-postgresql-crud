package com.zeynepdogru.services;

import java.util.List;

import com.zeynepdogru.entities.Student;

public interface IStudentService {
	
	public Student save(Student student);
	
	public List <Student> getAllStudents();
	
	public Student getStudentById(Integer id);
	
	public void deleteStudentById(Integer id);
	
	public Student updateStudentById(Student student, Integer id);

}
