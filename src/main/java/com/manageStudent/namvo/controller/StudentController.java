package com.manageStudent.namvo.controller;

import com.manageStudent.namvo.model.Student;
import com.manageStudent.namvo.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/student")
public class StudentController {
    @Autowired
    private StudentService studentService;

    @PostMapping("/add")
    public  String add(@RequestBody Student student){
        studentService.saveStudent(student);
        return "success";
    }

    @GetMapping("/getAll")
    public List<Student> getStudents(){
        return studentService.getAllStudents();
    }
}
