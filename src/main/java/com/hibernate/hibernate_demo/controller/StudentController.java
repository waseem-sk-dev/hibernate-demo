package com.hibernate.hibernate_demo.controller;

import java.util.Arrays;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.hibernate.hibernate_demo.model.Student;
import com.hibernate.hibernate_demo.service.StudentService;

public class StudentController {
	private static final StudentService service = new StudentService();
	private static final Logger logger = LoggerFactory.getLogger(StudentController.class);

	public static void startController() {
		// Use try-with-resources for auto-closing SessionFactory
		try {

			logger.info("\n============ Creating User ============");
			String studentName = "avi";
			String email = "avi@gmail.com";
			service.createStudent(studentName, email);

			logger.info("\n\n*********** Updating User ***********");
			Long studentId = 1L;
			service.updateStudent(studentId);

			logger.info("\n\n*********** Deleting User ***********");
			studentId = 1L;
			service.deleteStudent(studentId);

			logger.info("\n\n*********** Adding Multiple Records ***********");
			List<Student> studentList = Arrays.asList(new Student("sam", "sam@gmail.com"),
					new Student("ravi", "ravi@gmail.com"));
			service.addMultipleStudents(studentList);

			logger.info("\n\n*********** Demonstrating Get vs Load ***********");
			Long existingId = 3L, nonExistentId = 999L;
			service.demonstrateGetVsLoad(existingId, nonExistentId);

			logger.info("\n\n*********** Get All Students ***********");
			service.getAllStudents();

			logger.info("\n\n*********** Filter by exact Name ***********");
			String name = "Alice";
			service.getByName(name);

			logger.info("\n\n*********** Filter by email pattern ***********");
			String emailPattern = "@gmail.com";
			service.getByEmail(emailPattern);

			logger.info("\n\n*********** Student with Id greater than 3 ***********");
			Long input = 3L;
			service.getStudentGreater(input);

			logger.info("\n\n*********** Student with Id between  5 -10  ***********");
			Long start = 5L, end = 10L;
			service.getStudentBetweenIds(start, end);

			logger.info("\n\n*********** Student with names in a list ***********");
			List<String> nameList = Arrays.asList("Alice", "Bob", "Charlie");
			service.getSpecificName(nameList);

			logger.info("\n\n*********** Student name start with 'A' ***********");
			service.getStudentNameStartWith();

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
