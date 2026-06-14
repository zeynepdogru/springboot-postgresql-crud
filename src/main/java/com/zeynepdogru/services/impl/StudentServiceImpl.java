package com.zeynepdogru.services.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.zeynepdogru.mapper.StudentMapper;
import com.zeynepdogru.dto.CourseDto;
import com.zeynepdogru.dto.StudentDto;
import com.zeynepdogru.dto.StudentDtoUI;
import com.zeynepdogru.entities.Student;
import com.zeynepdogru.entities.Course;
import com.zeynepdogru.entities.Department;
import com.zeynepdogru.repository.IStudentRepository;
import com.zeynepdogru.services.ICourseService;
import com.zeynepdogru.services.IDepartmentService;
import com.zeynepdogru.services.IStudentService;

@Service
public class StudentServiceImpl implements IStudentService {
	
	@Autowired
    private IStudentRepository studentRepository;
	@Autowired
	private IDepartmentService departmentService;
	@Autowired
	private ICourseService courseService;
	@Autowired
	private StudentMapper studentMapper;
	
	@Override
public StudentDto save(StudentDtoUI studentUi) {

    Student student = studentMapper.toStudent(studentUi);
    Student dbStudent = studentRepository.save(student);
    StudentDto dto = studentMapper.toDto(dbStudent);

    return dto;
}
	
	@Override
	public List<StudentDto> getAllStudents() {

	    List<Student> studentList = studentRepository.findAll();
	    List<StudentDto> dtoList = new ArrayList<>();

	    for (Student student : studentList) {
	        StudentDto dtoStudent = studentMapper.toDto(student);
	        dtoList.add(dtoStudent);
	    }
	   return dtoList;
	}


@Override
	public StudentDto getStudentById(Integer id) {
		Optional<Student> dbStudentOptional = studentRepository.findById(id);
		if(dbStudentOptional.isEmpty()){
			return null;
		}
		Student student = dbStudentOptional.get();
		StudentDto dtoStudent = studentMapper.toDto(student);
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
			
			
			if(student.getDepartment()!=null) {
				Department department= departmentService.getDepartmentEntityById(student.getDepartment().getId());
				dbStudent.setDepartment(department);
			}
			List<Course> courseList= new ArrayList<>();
			if(student.getCourses()!=null) {
				for(CourseDto coursedto: student.getCourses()) {
					Course course= courseService.getCourseEntityById(coursedto.getId());
					courseList.add(course);
					
				}
				dbStudent.setCourses(courseList);
			}
			
		    Student updateStudent =  studentRepository.save(dbStudent);
		    StudentDto dtoStudent =new StudentDto();
			BeanUtils.copyProperties( updateStudent, dtoStudent);
		
			return dtoStudent;
		}
		return null;
	}

	
	

    
    
}
