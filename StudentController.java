package com.example.demo;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class StudentController {
		private List<Student> students=new ArrayList<>();
		public StudentController() {
			students.add(new Student(1,"Deep"));
			students.add(new Student(2,"Jay"));
		}
		@GetMapping("/students/{id}")
		public Student getStudentById(@PathVariable int id) {
			for(Student s:students) {
				if(s.getId()==id) {
					return s;
				}
			}
		throw new Studentnotfoundexception("Student not found by id"+id);
		}
		
}
