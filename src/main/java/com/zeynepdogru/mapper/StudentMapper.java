package com.zeynepdogru.mapper;

import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.zeynepdogru.dto.CourseDto;
import com.zeynepdogru.dto.DepartmentDto;
import com.zeynepdogru.dto.StudentDto;
import com.zeynepdogru.dto.StudentDtoUI;
import com.zeynepdogru.entities.Course;
import com.zeynepdogru.entities.Department;
import com.zeynepdogru.entities.Student;
import com.zeynepdogru.services.impl.CourseServiceImpl;
import com.zeynepdogru.services.impl.DepartmentServiceImpl;

@Component
public class StudentMapper {
	
	@Autowired
	private DepartmentServiceImpl departmentService;
	
	@Autowired
	private CourseServiceImpl courseService;
	
	public StudentDto toDto(Student student) {
		
		StudentDto studentDto= new StudentDto();
		studentDto.setFirstName(student.getFirstName());
		studentDto.setLastName(student.getLastName());
		
		if(student.getDepartment()!=null) {
			DepartmentDto departmentDto=departmentService.getDepartmentById(student.getDepartment().getId());
			studentDto.setDepartment(departmentDto);
		}
		
		List<CourseDto> courseList= new ArrayList<>();
		
		if(student.getCourses()!=null) {
			for(Course course: student.getCourses()) {
				CourseDto courseDto= courseService.getCourseById(course.getId());
				courseList.add(courseDto);
			}
			studentDto.setCourses(courseList);
		}
		
	return studentDto;
 }
	
	public Student toStudent(StudentDtoUI studentDtoUi) {
		
		Student student= new Student();
		student.setFirstName(studentDtoUi.getFirstName());
		student.setLastName(studentDtoUi.getLastName());
		student.setBirthofDate(studentDtoUi.getBirthofDate());
		
		
		if(studentDtoUi.getDepartment()!=null) {
			Department department= departmentService.getDepartmentEntityById(studentDtoUi.getDepartment().getId());
			student.setDepartment(department);
		}
		
		List <Course> courseList = new ArrayList<>();
		if(studentDtoUi.getCourses()!=null) {
			for(CourseDto courseDto: studentDtoUi.getCourses()) {
				Course course= courseService.getCourseEntityById(courseDto.getId());
				courseList.add(course);				
			}
			student.setCourses(courseList);
		}
		return student;
	}
	

}
























