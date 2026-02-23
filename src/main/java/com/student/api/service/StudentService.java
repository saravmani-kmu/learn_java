package com.student.api.service;

import com.student.api.model.Student;
import com.student.api.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    /**
     * Retrieve all students from the database.
     */
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    /**
     * Create and save a new student.
     */
    public Student createStudent(Student student) {
        return studentRepository.save(student);
    }
}
