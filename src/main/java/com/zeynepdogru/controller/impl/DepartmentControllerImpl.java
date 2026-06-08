package com.zeynepdogru.controller.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.zeynepdogru.controller.IDepartmentController;
import com.zeynepdogru.dto.DepartmentDto;
import com.zeynepdogru.entities.Department;
import com.zeynepdogru.services.IDepartmentService;

@RestController
@RequestMapping(path="/department")
public class DepartmentControllerImpl implements IDepartmentController {
	
	@Autowired
	private IDepartmentService departmentService;

	@Override
	@PostMapping(path="/save")
	public DepartmentDto saveDepartment(@RequestBody Department departmentUi) {
		return departmentService.saveDepartment(departmentUi);
	}

}
