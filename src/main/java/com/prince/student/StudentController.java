package com.prince.student;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
public class StudentController {

    @GetMapping("/students")
    public List<Student> getStudents() {

        List<Student> students = new ArrayList<>();

        students.add(new Student(1L, "Prince", 20));
        students.add(new Student(2L, "John", 22));
        students.add(new Student(3L, "Mary", 19));

        return students;
    }
}