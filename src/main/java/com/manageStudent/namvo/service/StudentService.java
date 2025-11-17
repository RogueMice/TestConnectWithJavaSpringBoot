package com.manageStudent.namvo.service;


import com.manageStudent.namvo.model.Student;

import java.util.List;

public interface StudentService {

    public Student saveStudent(Student student);

    public List<Student> getAllStudents();

}
