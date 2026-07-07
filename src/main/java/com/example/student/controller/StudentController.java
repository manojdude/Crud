package com.example.student.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.student.model.Student;
import com.example.student.response.OperationResponse;
import com.example.student.service.StudentService;

import jakarta.servlet.http.HttpServletRequest;

@RestController
@Transactional
@RequestMapping(value = "/api", produces = MediaType.APPLICATION_JSON_VALUE)
public class StudentController {

	@Autowired
	StudentService studentService;

	@RequestMapping(value = "/student", method = RequestMethod.POST, produces = { "application/json" })
	public OperationResponse student(@RequestBody Student student) {
		OperationResponse resp = studentService.addStudent(student);
		return resp;
	}

	@RequestMapping(value = "/student/{studentId}", method = RequestMethod.GET)
	public Student getStudentDetails(@PathVariable("studentId") Long studentId) {
		Student student = studentService.getStudentDetails(studentId);
		return student;
	}

	@RequestMapping(value = "/student/{studentId}", method = RequestMethod.PUT, produces = { "application/json" })
	public OperationResponse updateStudent(@PathVariable("studentId") Long studentId, @RequestBody Student student) {
		OperationResponse resp = studentService.updateStudent(studentId, student);
		return resp;
	}

	@RequestMapping(value = "/student/{studentId}", method = RequestMethod.DELETE, produces = { "application/json" })
	public OperationResponse deleteQuotes(@PathVariable("studentId") Long studentId, HttpServletRequest req) {
		OperationResponse resp = studentService.deleteStudent(studentId);
		return resp;
	}
}
