package com.manageStudent.namvo.repository;

import com.manageStudent.namvo.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepository extends JpaRepository<com.manageStudent.namvo.model.Student,Integer> {
}
