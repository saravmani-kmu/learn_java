package com.student.api.controller;

import com.student.api.model.Student;
import com.student.api.service.StudentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
@Tag(name = "Student", description = "Student management APIs")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    // -------------------------------------------------------
    // GET /api/students  - Retrieve all students
    // -------------------------------------------------------
    @GetMapping
    @Operation(
        summary = "Get all students",
        description = "Returns a list of all students stored in the database"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Successfully retrieved list",
            content = @Content(mediaType = "application/json",
                schema = @Schema(implementation = Student.class)))
    })
    public ResponseEntity<List<Student>> getAllStudents() {
        List<Student> students = studentService.getAllStudents();
        return ResponseEntity.ok(students);
    }

    // -------------------------------------------------------
    // POST /api/students  - Create a new student
    // -------------------------------------------------------
    @PostMapping
    @Operation(
        summary = "Create a new student",
        description = "Creates a new student record and saves it to the database"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "201", description = "Student created successfully",
            content = @Content(mediaType = "application/json",
                schema = @Schema(implementation = Student.class))),
        @ApiResponse(responseCode = "400", description = "Invalid input data",
            content = @Content)
    })
    public ResponseEntity<Student> createStudent(@Valid @RequestBody Student student) {
        Student created = studentService.createStudent(student);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }
}
