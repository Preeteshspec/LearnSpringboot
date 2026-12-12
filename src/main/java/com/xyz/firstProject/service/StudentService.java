package com.xyz.firstProject.service;

import java.util.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.xyz.firstProject.model.Student;
import com.xyz.firstProject.repository.StudentRepository;

@Service
public class StudentService {

  @Autowired
  private StudentRepository students;

  public List<Student> getAllStudent() {
    return students.findAll();
  }

  public Student getStudentById(int id) {
    return students.findById(id).orElse(null);
  }

  public Student addStudent(Student s) {
    students.save(s);
    return s;
  }

  public void deleteStudent(int id) {
    students.deleteById(id);
  }

  public String updateStudentName(int id, String name) {
    Student student = students.findById(id).orElse(null);
    if (student != null) {
      student.name = name;
      students.save(student);
      return "Student is updated";
    }
    return "Student not found";
  }

}