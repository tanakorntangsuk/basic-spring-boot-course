package com.example3.cruddemo;

import com.example3.cruddemo.dao.StudentDAO;
import com.example3.cruddemo.entity.Student;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.boot.CommandLineRunner;

import java.util.List;

@SpringBootApplication
public class CruddemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(CruddemoApplication.class, args);
	}


	@Bean
	public CommandLineRunner commandLineRunner (StudentDAO studentDAO){
		return runner -> {
			createStudents(studentDAO);
//			readStudent(studentDAO);
//			queryForStudents(studentDAO);
//			queryForStudentsByLastName(studentDAO);
//			updateStudent(studentDAO);
//			deleteStudent(studentDAO);
//			deleteStudentAll(studentDAO);
		};
	}

	private void deleteStudentAll(StudentDAO studentDAO) {
		int nunRowsDelete = studentDAO.deleteAll();
		System.out.println("Delete row count: " + nunRowsDelete);
	}

	private void deleteStudent(StudentDAO studentDAO) {
		// get student by id
		int studentId = 4;
		System.out.println("Delete student id: " + studentId);
		studentDAO.delete(studentId);
	}

	private void updateStudent(StudentDAO studentDAO) {
		// get student by id
		int studentId = 2;
		System.out.println("get student id: " + studentId);
		Student myStudent = studentDAO.findById(studentId);

		// change student and update
		System.out.println("old name student: " + myStudent.getFirstName());
		myStudent.setFirstName("jarupin");
		studentDAO.update(myStudent);

		//show
		System.out.println("update student: " + myStudent);
	}

	//get by last name
	private void queryForStudentsByLastName(StudentDAO studentDAO) {
		List<Student> students = studentDAO.findByLastName("demo02");
		for (Student tempStudent : students){
			System.out.println(tempStudent);
		}
	}

	// get All
	private void queryForStudents(StudentDAO studentDAO) {
		List<Student> students = studentDAO.findAll();
		// display list of student
		for (Student tempStudent : students){
			System.out.println(tempStudent);
		}
	}

	// readStudent by id
	private void readStudent(StudentDAO studentDAO) {
		Student student = studentDAO.findById(1);
		System.out.println(student);
	}


	// mock createStudent to DB nonRun API
	private void createStudents(StudentDAO studentDAO) {
		// mock createStudent
		Student student = new Student("test01","demo01","test.d@test.com");
		// save to DB
		studentDAO.save(student);

		System.out.println("createStudents: " +student.getId() + student.getFirstName() + " succeed");
	}
}
