package com.infybuzz.controller;

import com.infybuzz.entity.Student;
import com.infybuzz.entity.StudentEvent;
import com.infybuzz.service.A;
import com.infybuzz.service.StudentProducer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.infybuzz.request.CreateStudentRequest;
import com.infybuzz.response.StudentResponse;
import com.infybuzz.service.StudentService;

@RestController
@RequestMapping("/api/student")
public class StudentController {

	@Autowired
	private StudentProducer studentProducer;
	@Autowired
	A a;

	@PostMapping("/createStudentKafka")
	public String createStudent(@RequestBody Student student1) {
		StudentEvent studentEvent = new StudentEvent();
		studentEvent.setStudent(student1);
		studentEvent.setStatus("PENDING");
		studentEvent.setMessage("Student loaded");
		studentProducer.sendMessage("Hi this is kafka Message");
		return "Student created successfully";
	}
	@Autowired
	StudentService studentService;
	
	@PostMapping("/create")
	public StudentResponse createStudent (@RequestBody CreateStudentRequest createStudentRequest) {
		return studentService.createStudent(createStudentRequest);
	}
	@GetMapping("circularDependency")
	public int circularDependency()
	{
		return(a.result());
    }
	
	@GetMapping("getById/{id}")
	public StudentResponse getById (@PathVariable int id) {
		System.out.println(a.result());
		return studentService.getById(id);
	}


	
}
