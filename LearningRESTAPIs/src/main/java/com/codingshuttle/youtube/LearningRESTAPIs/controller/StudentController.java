package com.codingshuttle.youtube.LearningRESTAPIs.controller;

import com.codingshuttle.youtube.LearningRESTAPIs.dto.StudentDto;
import com.codingshuttle.youtube.LearningRESTAPIs.service.StudentService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    // GET ALL
    @GetMapping
    public List<StudentDto> getStudents() {
        return studentService.getAllStudents();
    }

    // POST
    @PostMapping
    public StudentDto createStudent(@RequestBody StudentDto dto) {
        return studentService.createStudent(dto);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public String deleteStudent(@PathVariable Long id) {
        studentService.deleteStudent(id);
        return "Student deleted successfully with id " + id;
    }

    // PUT
    @PutMapping("/{id}")
    public StudentDto updateStudent(
            @PathVariable Long id,
            @RequestBody StudentDto dto) {
        return studentService.updateStudent(id, dto);
    }

    // PATCH
    @PatchMapping("/{id}")
    public StudentDto patchStudent(
            @PathVariable Long id,
            @RequestBody StudentDto dto) {
        return studentService.patchStudent(id, dto);
    }
}
