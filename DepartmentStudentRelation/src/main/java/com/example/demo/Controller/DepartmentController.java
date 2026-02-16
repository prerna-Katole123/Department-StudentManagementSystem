package com.example.demo.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Dto.DepartmentDto;
import com.example.demo.Entity.Department;
import com.example.demo.Service.DepartmentService;

@RestController
public class DepartmentController {

	@Autowired
	DepartmentService departmentService;

	@PostMapping("department")
	public ResponseEntity<String> saveDepartment(@RequestBody DepartmentDto departmentDto) {
		departmentService.saveDepartment(departmentDto);
		return new ResponseEntity<String>("department created", HttpStatus.CREATED);
	}

	@GetMapping("department/{id}")
	public ResponseEntity<Department> getDepartment(@PathVariable int id) {
		Department department = departmentService.getDepartment(id);
		return new ResponseEntity<Department>(department, HttpStatus.OK);
	}

	@GetMapping("departments")
	public ResponseEntity<List<Department>> getAllDepartments() {
		List<Department> list = departmentService.getAllDepartments();
		return new ResponseEntity<List<Department>>(list, HttpStatus.OK);
	}

}
