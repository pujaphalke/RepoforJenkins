package com.springboot.login.app.repository;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.springboot.login.app.model.Student;

@Repository
public class StudentRepositoryImpl implements StudentRepository{

	List<Student>list=new ArrayList<Student>();
	
	@Override
	public void saveStudent(Student s) 
	{
		list.add(s);
	}

	@Override
	public List<Student> getAllstudent() {
		return list;
	}

	@Override
	public List<Student> getdatabyUP(String username, String password)
	{
		List<Student> l=new ArrayList<Student>();
		for(Student stu:list)
		{
		if(username.equals(stu.getUsername()) && password.equals(stu.getPassword()))
		{
			int index = list.indexOf(stu);
			Student st =list.get(index);
			l.add(st);
			break;
		}
		}
		return l;
	}

	@Override
	public List<Student> deleteStudent(int rollno)
	{
		for(Student stu:list)
		{
			if(rollno==stu.getRollno())
			{
				int index=list.indexOf(stu);
				list.remove(index);
				break;
			}
		}
		return list;
	}

	@Override
	public Student editStudent(int rollno) 
	{
		Student st=null;
		for(Student stu:list)
		{
			if(rollno==stu.getRollno())
			{
				int index=list.indexOf(stu);
				st=list.get(index);
				break;
			}	
		}
		return st;
	}

	@Override
	public List<Student> updateStudent(Student s) {
		
		List<Student> l=new ArrayList<Student>();
		for(Student stu:list)
		{
			if(stu.getRollno()==s.getRollno())
			{
				int index=list.indexOf(stu);
//				Student st=list.get(index);
//				st=s;
				list.set(index, s);
				break;
			}
		}
		return getAllstudent();
	}

}
