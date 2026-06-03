package com.zeynepdogru.services.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.zeynepdogru.dto.StudentDto;
import com.zeynepdogru.dto.StudentDtoUI;
import com.zeynepdogru.entities.Student;
import com.zeynepdogru.repository.IStudentRepository;
import com.zeynepdogru.services.IStudentService;

@Service
public class StudentServiceImpl implements IStudentService {
	
	@Autowired
     private IStudentRepository studentRepository;
	
	@Override
	public StudentDto save(StudentDtoUI student) {
		Student newStudent = new Student();
		BeanUtils.copyProperties(student, newStudent);
		Student dbStudent = studentRepository.save(newStudent);
		
		StudentDto dtoStudent =new StudentDto();
		BeanUtils.copyProperties(dbStudent, dtoStudent);
		return dtoStudent;
	}
	
    @Override
	public List<StudentDto> getAllStudents(){
    	 List <Student> studentList = studentRepository.findAll();
    	 List <StudentDto> dtoList =new  ArrayList<>();
    	 
    	 for(Student student: studentList) {
    		 StudentDto dtoStudent =new StudentDto();
    		 BeanUtils.copyProperties(student, dtoStudent);
    		 dtoList.add(dtoStudent);
    	 }
		return dtoList;
	}


	@Override
	public StudentDto getStudentById(Integer id) {
		Optional<Student> dbStudentOptional = studentRepository.findById(id);
		StudentDto dtoStudent = new StudentDto();
		
		if(dbStudentOptional.isPresent()) {
			BeanUtils.copyProperties(dbStudentOptional.get(), dtoStudent);
		}
		return dtoStudent;
	}

	@Override
	public void deleteStudentById(Integer id) {
		studentRepository.deleteById(id);
	}
	
	@Override
	public void deleteAllStudents() {
		studentRepository.deleteAll();
	}

	@Override
	public StudentDto updateStudentById(StudentDtoUI student, Integer id) {
		Optional<Student> dbStudentOptional = studentRepository.findById(id);
		
		if(dbStudentOptional.isPresent()) {
			Student dbStudent = dbStudentOptional.get();
			dbStudent.setFirstName(student.getFirstName());
			dbStudent.setLastName(student.getLastName());
			dbStudent.setBirthofDate(student.getBirthofDate());
			
			
		    Student updateStudent =  studentRepository.save(dbStudent);
		    StudentDto dtoStudent =new StudentDto();
			BeanUtils.copyProperties( updateStudent, dtoStudent);
		
			return dtoStudent;
		}
		return null;
	}

	
	

    
    
}
