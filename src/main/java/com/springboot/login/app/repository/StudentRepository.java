package com.springboot.login.app.repository;

import java.util.List;

import com.springboot.login.app.model.Student;

public interface StudentRepository {

	public void saveStudent(Student s);
	public List<Student> getAllstudent();
	public List<Student> getdatabyUP(String username, String password);
	public List<Student> deleteStudent(int rollno);
	public Student editStudent(int rollno);
	public List<Student> updateStudent(Student s);

}
