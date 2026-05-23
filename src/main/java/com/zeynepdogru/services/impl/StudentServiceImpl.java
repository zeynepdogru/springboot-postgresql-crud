package com.zeynepdogru.services.impl;

import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.zeynepdogru.entities.Student;
import com.zeynepdogru.repository.IStudentRepository;
import com.zeynepdogru.services.IStudentService;

@Service
public class StudentServiceImpl implements IStudentService {
	
	@Autowired
     private IStudentRepository studentRepository;
	
	@Override
	public Student save(Student student) {
		return studentRepository.save(student);
	}
	
    @Override
	public List<Student> getAllStudents(){
		return studentRepository.findAll();
	}

	@Override
	public Student getStudentById(Integer id) {
		Optional<Student> dbStudentOptional = studentRepository.findById(id);
		if (!dbStudentOptional.isEmpty()) {
			return dbStudentOptional.get();
		}
		return null;
	}

	@Override
	public void deleteStudentById(Integer id) {
		studentRepository.deleteById(id);
	}

	@Override
	public Student updateStudentById(Student student, Integer id) {
		Student dbStudent = getStudentById(id);
		if(dbStudent!=null) {
			dbStudent.setFirstName(student.getFirstName());
			dbStudent.setLastName(student.getLastName());
			dbStudent.setBirthofDate(student.getBirthofDate());
			
			return studentRepository.save(dbStudent);
		}
		return null;
	}
	
    
    
}
