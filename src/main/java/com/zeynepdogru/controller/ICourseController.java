package com.zeynepdogru.controller;

import com.zeynepdogru.dto.CourseDto;
import com.zeynepdogru.entities.Course;

public interface ICourseController {

	public CourseDto saveCourse(Course courseUi);

}
