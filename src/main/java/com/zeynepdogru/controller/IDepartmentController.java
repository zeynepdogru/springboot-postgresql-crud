package com.zeynepdogru.controller;

import com.zeynepdogru.dto.DepartmentDto;
import com.zeynepdogru.entities.Department;

public interface IDepartmentController {

	public DepartmentDto saveDepartment(Department departmentUi); 

}
