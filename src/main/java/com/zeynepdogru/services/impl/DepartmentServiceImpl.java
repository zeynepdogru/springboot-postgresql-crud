package com.zeynepdogru.services.impl;

import java.util.Optional;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.zeynepdogru.dto.DepartmentDto;
import com.zeynepdogru.entities.Department;
import com.zeynepdogru.repository.IDepartmentRepository;
import com.zeynepdogru.services.IDepartmentService;


@Service
public class DepartmentServiceImpl implements IDepartmentService {

    @Autowired
    private IDepartmentRepository departmentRepository;
    
    @Override
	public DepartmentDto saveDepartment(Department departmentUi) {
    	
    	Department department =departmentRepository.save(departmentUi);
    	DepartmentDto departmentDto= new DepartmentDto();
    	BeanUtils.copyProperties(department, departmentDto);
    	
		return departmentDto;
		
	}

    @Override
    public DepartmentDto getDepartmentById(Integer id) {

        DepartmentDto departmentDto = new DepartmentDto();

        Optional<Department> optional = departmentRepository.findById(id);

        if(optional.isPresent()) {
            BeanUtils.copyProperties(optional.get(), departmentDto);
        }

        return departmentDto;
    }

	@Override
	public Department getDepartmentEntityById(Integer id) {
		Optional<Department> optional = departmentRepository.findById(id);
		
		if(optional.isPresent()) {
			return optional.get();
		}
		return null;
	}

	
}