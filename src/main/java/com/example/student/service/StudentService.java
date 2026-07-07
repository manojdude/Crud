package com.example.student.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.student.model.Student;
import com.example.student.repo.StudentRepo;
import com.example.student.response.CrudOperationResponse;
import com.example.student.response.OperationResponse;
import com.example.student.response.ResponseStatusEnum;
@Service
public class StudentService {

	@Autowired
	StudentRepo studentRepo;

	public OperationResponse addStudent(Student student) {
		OperationResponse resp = new OperationResponse();
		Student savedStudent = new Student();

		try {
			savedStudent = studentRepo.save(student);
			resp.setOperationStatus(ResponseStatusEnum.SUCCESS);
			resp.setOperationMessage("Student Added");
		} catch (Exception e) {
			resp.setOperationStatus(ResponseStatusEnum.ERROR);
			resp.setOperationMessage("Student Not Added");
			return resp;
		}
		return resp;
	}

	// Read Student
	public Student getStudentDetails(Long quotesId) {
		CrudOperationResponse resp = new CrudOperationResponse();
		Student student = studentRepo.findById(quotesId).get();

		return student;

	}

	// Update Student
	public OperationResponse updateStudent(Long studentId, Student student) {
		OperationResponse resp = new OperationResponse();
		Student existingstudent = studentRepo.findById(studentId).get();

		if (studentRepo.existsById(studentId)) {
			existingstudent.setFirstName(student.getFirstName());
			existingstudent.setLastName(student.getLastName());
			existingstudent.setEmail(student.getEmail());
			existingstudent.setPhone(student.getPhone());
			try {
				Student	updatedstudent = studentRepo.save(student);
				resp.setOperationStatus(ResponseStatusEnum.SUCCESS);
				resp.setOperationMessage("Student Updated");
			} catch (Exception e) {
				resp.setOperationStatus(ResponseStatusEnum.ERROR);
				resp.setOperationMessage("Student Not Updated");
				return resp;
			}
		}else {
			resp.setOperationStatus(ResponseStatusEnum.ERROR);
			resp.setOperationMessage("Student Not Found");
			return resp;
		}
		return resp;

	}

	public OperationResponse deleteStudent(Long studentId) {
		OperationResponse resp = new OperationResponse();

		try {
			if (studentRepo.existsById(studentId)) {
				studentRepo.deleteById(studentId);
				resp.setOperationStatus(ResponseStatusEnum.SUCCESS);
				resp.setOperationMessage("Student Deleted");
			} else {
				resp.setOperationStatus(ResponseStatusEnum.ERROR);
				resp.setOperationMessage("No Student Exist");
			}
		} catch (Exception ge) {

			resp.setOperationStatus(ResponseStatusEnum.ERROR);
			resp.setOperationMessage(ge.getMessage());
		}
		return resp;
	}
}
