package com.zeynepdogru.services.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.zeynepdogru.dto.CourseDto;
import com.zeynepdogru.dto.DepartmentDto;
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
	
	@Override
public StudentDto save(StudentDtoUI studentUi) {

    Student student = new Student();

    student.setFirstName(studentUi.getFirstName());
    student.setLastName(studentUi.getLastName());
    student.setBirthofDate(studentUi.getBirthofDate());

    // department
    if (studentUi.getDepartment() != null) {
        Department department =
                departmentService.getDepartmentEntityById(
                        studentUi.getDepartment().getId()
                );
        student.setDepartment(department);
    }

    // courses
    if (studentUi.getCourses() != null && !studentUi.getCourses().isEmpty()) {

        List<Course> courseList = new ArrayList<>();

        for (CourseDto courseDto : studentUi.getCourses()) {

            Course course =
                    courseService.getCourseEntityById(courseDto.getId());

            courseList.add(course);
        }

        student.setCourses(courseList);
    }

    Student dbStudent = studentRepository.save(student);

    StudentDto dto = new StudentDto();

    dto.setFirstName(dbStudent.getFirstName());
    dto.setLastName(dbStudent.getLastName());

    // department DTO
    if (dbStudent.getDepartment() != null) {

        DepartmentDto departmentDto =
                departmentService.getDepartmentById(
                        dbStudent.getDepartment().getId()
                );

        dto.setDepartment(departmentDto);
    }

    // course DTO list
    List<CourseDto> courseDtos = new ArrayList<>();

    if (dbStudent.getCourses() != null) {

        for (Course course : dbStudent.getCourses()) {

            CourseDto courseDto =
                    courseService.getCourseById(course.getId());

            courseDtos.add(courseDto);
        }
    }

    dto.setCourses(courseDtos);

    return dto;
}
	
	@Override
	public List<StudentDto> getAllStudents() {

	    List<Student> studentList = studentRepository.findAll();
	    List<StudentDto> dtoList = new ArrayList<>();

	    for (Student student : studentList) {

	        StudentDto dtoStudent = new StudentDto();
	        BeanUtils.copyProperties(student, dtoStudent);

	        // department
	        if (student.getDepartment() != null) {

	            DepartmentDto departmentDto =
	                    departmentService.getDepartmentById(
	                            student.getDepartment().getId()
	                    );

	            dtoStudent.setDepartment(departmentDto);
	        }

	        // course
	        List<CourseDto> courseList = new ArrayList<>();

	        if (student.getCourses() != null) {

	            for (Course course : student.getCourses()) {

	                CourseDto courseDto =
	                        courseService.getCourseById(course.getId());

	                if (courseDto != null) {
	                    courseList.add(courseDto);
	                }
	            }
	        }

	        dtoStudent.setCourses(courseList);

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
		StudentDto dtoStudent = new StudentDto();
		BeanUtils.copyProperties(student, dtoStudent);
		
		if(student.getDepartment()!=null) {
			DepartmentDto department= departmentService.getDepartmentById(student.getDepartment().getId());
			dtoStudent.setDepartment(department);
		}
		
		List<CourseDto> coursedtolist = new ArrayList<>();
		if(student.getCourses()!= null) {
			for(Course course: student.getCourses()) {
				CourseDto courseDto = courseService.getCourseById(course.getId());
				
				if(courseDto!=null) {
				coursedtolist.add(courseDto);
			}
			dtoStudent.setCourses(coursedtolist);
		}
		
		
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
