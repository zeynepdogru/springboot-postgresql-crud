package com.zeynepdogru.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.web.bind.annotation.RestController;

import com.zeynepdogru.entities.Department;

@RestController
public interface IDepartmentRepository extends JpaRepository<Department, Integer> {

}
