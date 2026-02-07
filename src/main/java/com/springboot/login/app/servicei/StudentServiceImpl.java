package com.springboot.login.app.servicei;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.springboot.login.app.model.Student;
import com.springboot.login.app.repository.StudentRepository;

@Service
public class StudentServiceImpl implements StudentServiceI{
	@Autowired
	StudentRepository sr;

	@Override
	public void saveStudent(Student s) {
		sr.saveStudent(s);
		
	}

	@Override
	public List<Student> getAllstudent() {
		
		return sr.getAllstudent();
	}

	@Override
	public List<Student> getdatabyUP(String username, String password) {
		// TODO Auto-generated method stub
		return sr.getdatabyUP(username, password);
	}

	@Override
	public List<Student> deleteStudent(int rollno) {
		// TODO Auto-generated method stub
		return sr.deleteStudent(rollno);
	}

	@Override
	public Student editStudent(int rollno) {
		// TODO Auto-generated method stub
		return sr.editStudent(rollno);
	}

	@Override
	public List<Student> updateStudent(Student s) {
		return sr.updateStudent(s);
		
		
	}

}
