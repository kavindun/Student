package com.example.Student;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;
@RestController
public class StudentController {
    private List<Student> students=new ArrayList<>();

    @GetMapping(path="/students")
    public List<Student> findAll(){
        return students;
    }
    @PostMapping("/students")
    public String createJobs(@RequestBody Student student){
        students.add(student);
        return "Student added success";
    }
}
