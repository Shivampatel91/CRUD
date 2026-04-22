package com.crud.application.controller;

import com.crud.application.dto.ApiResponse;
import com.crud.application.dto.StudentDto;
import com.crud.application.service.StudentService;
import jakarta.persistence.Access;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/user")
public class StudentController {

    @Autowired
    private StudentService studentService;

    @PostMapping("/create-student")
    public ResponseEntity<ApiResponse>  createStudent(@RequestBody StudentDto StudentDto) {
       StudentDto studentDto =  studentService.create(StudentDto);
       return  new ResponseEntity<>(new ApiResponse(200,"created",studentDto), HttpStatus.OK);
    };
}
