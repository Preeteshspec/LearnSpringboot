package com.xyz.firstProject.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.xyz.firstProject.model.Student;

public interface StudentRepository extends JpaRepository<Student, Integer> {

}