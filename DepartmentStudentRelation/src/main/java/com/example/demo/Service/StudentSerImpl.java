package com.example.demo.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.example.demo.StudentSerException;
import com.example.demo.Entity.Student;
import com.example.demo.Repo.StudentRepo;

@Service
public class StudentSerImpl implements StudentService {

	private StudentRepo studentRepo;

	public StudentSerImpl(StudentRepo studentRepo) {
		this.studentRepo = studentRepo;
	}

	@Override
	public void saveStudent(Student student) {
		studentRepo.save(student);

	}

	@Override
	public Student getStudent(int id) {
		Optional<Student> optional = studentRepo.findById(id);
		if (optional.isEmpty()) {
			throw new StudentSerException("student not present with id:" + id, HttpStatus.NOT_FOUND);
		}
		return optional.get();
	}

	@Override
	public List<Student> getAllStudents() {
		return studentRepo.findAll();
	}

}
