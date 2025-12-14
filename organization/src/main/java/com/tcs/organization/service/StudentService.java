package com.tcs.organization.service;

import com.tcs.organization.model.StudentRequest;
import com.tcs.organization.model.StudentResponse;

public interface StudentService {

    public StudentResponse createStudent(StudentRequest studentRequest);

    public StudentResponse fetchStudent(StudentRequest studentRequest);

    //public StudentResponse updateStudent(StudentRequest studentRequest);

    // public StudentResponse deleteStudent(StudentRequest studentRequest);

    // public StudentResponseList fetchAllStudents();

}
