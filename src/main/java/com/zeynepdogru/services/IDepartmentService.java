package com.zeynepdogru.services;

import com.zeynepdogru.dto.DepartmentDto;
import com.zeynepdogru.entities.Department;


public interface IDepartmentService {
	
	public DepartmentDto saveDepartment(Department departmentUi); 
	
	public DepartmentDto getDepartmentById(Integer id);
	
	public Department getDepartmentEntityById(Integer id);

}
