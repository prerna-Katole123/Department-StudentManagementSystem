package com.example.demo.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.example.demo.DepartmentSerException;
import com.example.demo.Dto.DepartmentDto;
import com.example.demo.Entity.Department;
import com.example.demo.Entity.Student;
import com.example.demo.Repo.DepartmentRepo;
import com.example.demo.Repo.StudentRepo;

@Service
public class DepartmentSerImpl implements DepartmentService {

	@Autowired
	DepartmentRepo departmentRepo;

	@Autowired
	StudentRepo studentRepo;

	@Override
	public void saveDepartment(DepartmentDto departmentDto) {
		Department department = new Department();
		department.setHodName(departmentDto.getHodName());
		department.setName(departmentDto.getName());

		List<Student> students = departmentDto.getStudent();
		for (Student stud : students) {
			stud.setDepartment(department);
			studentRepo.save(stud);
		}

	}

	@Override
	public Department getDepartment(int id) {
		Optional<Department> optional = departmentRepo.findById(id);

		if (optional.isEmpty()) {
			throw new DepartmentSerException("department is not present with id:" + id, HttpStatus.NOT_FOUND);
		}
		return optional.get();
	}

	@Override
	public List<Department> getAllDepartments() {
		return departmentRepo.findAll();
	}

}
