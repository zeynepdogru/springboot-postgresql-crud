package com.zeynepdogru.controller.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.zeynepdogru.controller.ICourseController;
import com.zeynepdogru.dto.CourseDto;
import com.zeynepdogru.entities.Course;
import com.zeynepdogru.services.ICourseService;


@RestController
@RequestMapping(path = "/course")
public class CourseControllerImpl implements ICourseController {
	
	@Autowired
	private ICourseService courseService;

	@Override
	@PostMapping(path = "/save")
	public CourseDto saveCourse(@RequestBody Course courseUi) {
		return courseService.saveCourse(courseUi);
	}

}
