package com.zeynepdogru.controller.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.zeynepdogru.controller.IStudentController;
import com.zeynepdogru.entities.Student;
import com.zeynepdogru.services.IStudentService;

@RestController
@RequestMapping( path="/rest/api/student")
public class StudentControllerImpl implements IStudentController{
	
	
	@Autowired
	private IStudentService studentService;

	
	@Override
	@PostMapping( path = "/save")
	public Student save(@RequestBody Student student) {
		return studentService.save(student);
	}

	@Override
	@GetMapping(path= "/list")
	public List<Student> getAllStudents() {
		return studentService.getAllStudents();
	}

	@Override
	@GetMapping(path = "/list/{id}")
	public Student getStudentById(@PathVariable Integer id) {
		return studentService.getStudentById(id);
	}

	@Override
	@DeleteMapping(path="/delete/{id}")
	public void deleteStudentById(@PathVariable Integer id) {
		studentService.deleteStudentById(id);
		
	}

	@Override
	@PutMapping(path="/update/{id}")
	public Student updateStudentById( @RequestBody Student student,@PathVariable Integer id) {
		return studentService.updateStudentById(student, id);
	}	
}
