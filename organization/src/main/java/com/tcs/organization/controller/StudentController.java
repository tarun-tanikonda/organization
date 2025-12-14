package com.tcs.organization.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tcs.organization.model.StudentRequest;
import com.tcs.organization.model.StudentResponse;
import com.tcs.organization.service.StudentService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping(path = "/student")
public class StudentController {

    private StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @PostMapping(value = "/createStudent")
    public StudentResponse createStudent(@RequestBody StudentRequest studentRequest) {
        return studentService.createStudent(studentRequest);
    }

    //controller -> serviceimpl -> request -> serviceimpl -> daoimpl -> repository -> serviceimpl -> response -> controller
    @PostMapping(value = "/fetchStudent")
    public StudentResponse fetchStudent(@RequestBody StudentRequest studentRequest) {
        return studentService.fetchStudent(studentRequest);
    }

    // @PostMapping(value = "/updateStudent")
    // public StudentResponse updateStudent(@RequestBody StudentRequest studentRequest) {
    //     return studentService.updateStudent(studentRequest);
    // }

    // @PostMapping(value = "/deleteStudent")
    // public StudentResponse deleteStudent(@RequestBody StudentRequest studentRequest) {
    //     return studentService.deleteStudent(studentRequest);
    // }

    // @PostMapping(value = "/fetchAllStudents")
    // public StudentResponseList fetchAllStudents(){
    //     return studentService.fetchAllStudents();
    // }

}
