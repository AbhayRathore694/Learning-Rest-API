package com.codingshuttle.youtube.LearningRESTAPIs.service;


import com.codingshuttle.youtube.LearningRESTAPIs.dto.StudentDto;

import java.util.List;

public interface StudentService {

    List<StudentDto> getAllStudents();
    StudentDto createStudent(StudentDto dto);
    StudentDto updateStudent(Long id, StudentDto dto);
    StudentDto patchStudent(Long id, StudentDto dto);
    void deleteStudent(Long id);


}
