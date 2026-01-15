package com.codingshuttle.youtube.LearningRESTAPIs.service.Impl;

import com.codingshuttle.youtube.LearningRESTAPIs.dto.StudentDto;
import com.codingshuttle.youtube.LearningRESTAPIs.entity.Student;
import com.codingshuttle.youtube.LearningRESTAPIs.repository.StudentRepository;
import com.codingshuttle.youtube.LearningRESTAPIs.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StudentsServiceImpl implements StudentService {

    private final StudentRepository studentRepository;

    @Override
    public List<StudentDto> getAllStudents() {
        return studentRepository.findAll()
                .stream()
                .map(student -> new StudentDto(
                        student.getId(),
                        student.getName(),
                        student.getEmail()
                ))
                .toList();
    }

    @Override
    public StudentDto createStudent(StudentDto dto) {
        Student student = new Student();
        student.setName(dto.getName());
        student.setEmail(dto.getEmail());

        Student saved = studentRepository.save(student);

        return new StudentDto(
                saved.getId(),
                saved.getName(),
                saved.getEmail()
        );
    }

    @Override
    public StudentDto updateStudent(Long id, StudentDto dto) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        student.setName(dto.getName());
        student.setEmail(dto.getEmail());

        Student updated = studentRepository.save(student);

        return new StudentDto(
                updated.getId(),
                updated.getName(),
                updated.getEmail()
        );
    }

    @Override
    public StudentDto patchStudent(Long id, StudentDto dto) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        if (dto.getName() != null) {
            student.setName(dto.getName());
        }
        if (dto.getEmail() != null) {
            student.setEmail(dto.getEmail());
        }

        Student updated = studentRepository.save(student);

        return new StudentDto(
                updated.getId(),
                updated.getName(),
                updated.getEmail()
        );
    }

    @Override
    public void deleteStudent(Long id) {
        studentRepository.deleteById(id);
    }
}
