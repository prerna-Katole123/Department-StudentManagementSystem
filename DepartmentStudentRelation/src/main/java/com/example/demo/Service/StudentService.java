package com.example.demo.Service;

import java.util.List;

import com.example.demo.Entity.Student;

public interface StudentService {
	
	public void saveStudent(Student student);
	public Student getStudent(int id);
	public List<Student> getAllStudents();

}
