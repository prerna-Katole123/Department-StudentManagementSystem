package com.example.demo.Service;

import java.util.List;

import com.example.demo.Dto.DepartmentDto;
import com.example.demo.Entity.Department;

public interface DepartmentService {

	public void saveDepartment(DepartmentDto departmentDto);
	public Department getDepartment(int id);
	public List<Department> getAllDepartments();
}
