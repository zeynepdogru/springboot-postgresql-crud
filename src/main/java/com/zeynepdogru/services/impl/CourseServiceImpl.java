package com.zeynepdogru.services.impl;


import java.util.Optional;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.zeynepdogru.dto.CourseDto;
import com.zeynepdogru.entities.Course;
import com.zeynepdogru.repository.ICourseRepository;
import com.zeynepdogru.services.ICourseService;

@Service
public class CourseServiceImpl implements ICourseService{

	@Autowired
	private ICourseRepository courseRepository ;
	
	@Override
	public CourseDto saveCourse(Course courseUi) {
		Course course= courseRepository.save(courseUi);
		CourseDto courseDto= new CourseDto();
		BeanUtils.copyProperties(course, courseDto);
		return courseDto;
	}
	
	@Override
	public CourseDto getCourseById(Integer id)  {
		Optional<Course> optional = courseRepository.findById(id) ;
		
		if(optional.isPresent()) {
			Course course= optional.get();
			CourseDto courseDto= new CourseDto();
			BeanUtils.copyProperties(course, courseDto);
			
			return courseDto;
		}
		return null;
	}
	
	@Override
	public Course getCourseEntityById(Integer id)  {
		Optional<Course> optional = courseRepository.findById(id) ;
		
		if(optional.isPresent()) {
			Course course= optional.get();
			return course;
		}
		return null;
	}

	



}
