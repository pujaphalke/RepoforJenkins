package com.springboot.login.app.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.springboot.login.app.model.Student;
import com.springboot.login.app.servicei.StudentServiceI;

@Controller
public class StudentController {
	
	@Autowired
	StudentServiceI ssi;
	
	@RequestMapping("/")
	public String prelogin()
	{
		return "login";
	}
	@RequestMapping("/register")
	public String preRegister()
	{
		return "register";
	}
	@RequestMapping("/success")
	public String successpage()
	{
		return "success";
	}
	@RequestMapping("/save")
	public String saveStudent(@ModelAttribute Student s)
	{
		ssi.saveStudent(s);
		return "login";
	}
	@RequestMapping("/login")
    public String loginCheck(@RequestParam("username")String username,
    		                 @RequestParam("password")String password,Model m)
    {
		if(username.equals("Admin")&&password.equals("admin"))
		{
		List<Student>list = ssi.getAllstudent();
		if(!list.isEmpty())
		{
		m.addAttribute("stulist", list);
    	return "success";
		}else {
			return "login";
		}
		}
		else {
			
			List<Student> slist = ssi.getdatabyUP(username, password);
			if(!slist.isEmpty())
			{
			m.addAttribute("stulist", slist);
			return "success";
			}else {
				return "login";
			}
		}
	}
	@RequestMapping("/delete")
	public String deleteStudent(@RequestParam("rollno")int rollno,Model m)
	{
		List<Student>list=ssi.deleteStudent(rollno);
		m.addAttribute("stulist", list);
		return "success";
	}
	@RequestMapping("/edit")
	public String editStudent(@RequestParam("rollno")int rollno,Model m)
	{
		Student stu=ssi.editStudent(rollno);
		m.addAttribute("s", stu);
		return "edit";
	}
	@RequestMapping("/update")
	public String updateStudent(@ModelAttribute Student s,Model m)
	{
		 List<Student> l=ssi.updateStudent(s);
		 m.addAttribute("stulist", l);
		 
		return "success";
		
	}
}
