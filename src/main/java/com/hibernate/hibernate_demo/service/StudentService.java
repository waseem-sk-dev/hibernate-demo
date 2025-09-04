package com.hibernate.hibernate_demo.service;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.hibernate.hibernate_demo.dao.StudentDao;
import com.hibernate.hibernate_demo.model.Student;

public class StudentService {
	private final StudentDao dao = new StudentDao();
	private static final Logger logger = LoggerFactory.getLogger(StudentService.class);

	/**
	 * Create and persist a single Student
	 */
	public void createStudent(String studentName, String email) {
		if (studentName == null || studentName.isBlank()) {
			throw new IllegalArgumentException("Name cannot be empty!");
		}
		dao.createStudent(new Student(studentName, email));

	}

	/**
	 * Update an existing Student with ID = 1
	 */
	public void updateStudent(Long studentId) {
		dao.updateStudent(studentId);

	}

	/**
	 * Delete Student with ID = 1
	 */
	public void deleteStudent(Long studentId) {
		dao.deleteStudent(studentId);

	}

	/**
	 * Add multiple Students in a batch
	 */
	public void addMultipleStudents(List<Student> studentList) {
		dao.addMultipleStudents(studentList);
	}

	/**
	 * Demonstrates difference between get() and load()
	 */
	public void demonstrateGetVsLoad(Long existingId, Long nonExistentId) {
		dao.demonstrateGetVsLoad(existingId, nonExistentId);

	}

	public void getAllStudents() {
		dao.getAllStudents();
	}

	public void getByName(String name) {
		if (name == null || name.trim().isEmpty()) {
			logger.warn("Name is null or empty");
			return;
		}
		dao.getByName(name);
	}

	public void getByEmail(String emailPattern) {
		dao.getByEmail(emailPattern);

	}

	public void getStudentGreater(Long input) {
		dao.getStudentGreater(input);
	}

	public void getStudentBetweenIds(Long start, Long end) {
		dao.getStudentBetweenIds(start, end);
	}

	public void getSpecificName(List<String> nameList) {
		dao.getSpecificName(nameList);
	}

	public void getStudentNameStartWith() {
		dao.getStudentNameStartWith();
	}
}
