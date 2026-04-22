package com.crud.application.service;

import com.crud.application.dto.StudentDto;
import com.crud.application.entity.Student;
import com.crud.application.repository.StudentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class StudentService {

    @Autowired
    private StudentRepo studentRepo;

    public StudentDto create(StudentDto studentDto) {
        Student student = new Student();
        student.setLastName(studentDto.getLastName());
        studentRepo.save(student);

        return studentDto;
    }
}
