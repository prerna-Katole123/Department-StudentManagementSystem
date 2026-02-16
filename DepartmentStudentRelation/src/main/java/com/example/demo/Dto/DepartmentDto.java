package com.example.demo.Dto;

import java.util.List;

import com.example.demo.Entity.Student;

public class DepartmentDto {
private String name;
private String hodName;
private List<Student> student;
public String getName() {
	return name;
}
public void setName(String name) {
	this.name = name;
}
public String getHodName() {
	return hodName;
}
public void setHodName(String hodName) {
	this.hodName = hodName;
}
public List<Student> getStudent() {
	return student;
}
public void setStudent(List<Student> student) {
	this.student = student;
}


}
