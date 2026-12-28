package com.balu.demo;

import com.balu.demo.model.Student;
import com.balu.demo.service.StudentService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import java.sql.SQLOutput;
import java.util.List;

@SpringBootApplication
public class SpringJDBCExApplication {

	public static void main(String[] args) {

		ApplicationContext context = SpringApplication.run(SpringJDBCExApplication.class, args);
		Student s = context.getBean(Student.class);

//		s.setRollNo(101);
//		s.setName("Navin");
//		s.setMarks(78);

		StudentService service = context.getBean(StudentService.class);
		service.addStudent(s);

		List<Student> students = service.getStudents();
		System.out.println(students);

	}


}
