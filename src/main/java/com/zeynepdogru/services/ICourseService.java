package com.zeynepdogru.services;



import com.zeynepdogru.dto.CourseDto;
import com.zeynepdogru.entities.Course;

public interface ICourseService {
	
	public CourseDto saveCourse(Course courseUi);

	public Course getCourseEntityById(Integer id);
	
	public CourseDto getCourseById(Integer id);
}
