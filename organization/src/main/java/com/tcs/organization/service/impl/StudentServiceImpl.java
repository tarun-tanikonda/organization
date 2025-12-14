package com.tcs.organization.service.impl;

import org.springframework.stereotype.Service;

import com.tcs.organization.data.dao.StudentDAO;
import com.tcs.organization.data.entity.StudentEntity;
import com.tcs.organization.exception.StudentException;
import com.tcs.organization.model.StudentRequest;
import com.tcs.organization.model.StudentResponse;
import com.tcs.organization.service.StudentService;
import java.util.List;

import com.tcs.organization.model.Error;

@Service
public class StudentServiceImpl implements StudentService {

    private StudentDAO studentDAO;

    public StudentServiceImpl (StudentDAO studentDAO){
        this.studentDAO=studentDAO;
    }

    @Override
    public StudentResponse createStudent(StudentRequest studentRequest) {

        StudentResponse studentResponse = new StudentResponse();

        List<Error> errorList = StudentRequest.validateCreateStudentRequest(studentRequest);

        if(!errorList.isEmpty()){
            studentResponse.setErrorList(errorList);
            return studentResponse;
        }

        try {
            StudentEntity studentEntity = StudentRequest.copyTOStudentEntity(studentRequest);
            studentEntity = studentDAO.createStudent(studentEntity);
            if(studentEntity != null && studentEntity.getStudentId() !=null){
                studentResponse = StudentResponse.copyFromStudentEntity(studentEntity);
                studentResponse.setResponseMessage("student created successfully");
                studentResponse.setResponseCode(1000);
            }
        } catch (StudentException e) {
            Error error = new Error();
            // error.setErrorMessage(e.getMessage());
            error.setErrorCode(e.getErrorCode());
            studentResponse.getErrorList().add(error);
        }
        return studentResponse;
    }

    @Override
    public StudentResponse fetchStudent(StudentRequest studentRequest) {

        StudentResponse studentResponse = new StudentResponse();

        List<Error> errorList = StudentRequest.validateFetechStudent(studentRequest);

        if(!errorList.isEmpty()){
            studentResponse.setErrorList(errorList);
            return studentResponse;
        }
        try {
            StudentEntity studentEntity = StudentRequest.copyTOStudentEntity(studentRequest);
            studentEntity = studentDAO.fetchStudent(studentEntity);
            if(studentEntity!=null && studentEntity.getStudentId()!=null){
                studentResponse = StudentResponse.copyFromStudentEntity(studentEntity);
                studentResponse.setResponseMessage("Student Details");
                studentResponse.setResponseCode(3999);
            }
        } catch (StudentException e) {
            Error error = new Error();
            error.setErrorMessage(e.getMessage());
            error.setErrorCode(e.getErrorCode());
            studentResponse.getErrorList().add(error);
            
        }
        return studentResponse;
    }

    //@Override
    // public StudentResponse updateStudent(StudentRequest studentRequest) {
    //     StudentResponse studentResponse = new StudentResponse();
    //     List<Error> errorList = StudentRequest.validateUpdateStudentRequest(studentRequest);
    //     if(!errorList.isEmpty()){
    //         studentResponse.setErrorList(errorList);
    //         return studentResponse;
    //     }
    //     try {
            
    //     } catch (Exception e) {
            
    //     }
    // }

    // @Override
    // public StudentResponse deleteStudent(StudentRequest studentRequest) {
    //     // TODO Auto-generated method stub
    //     throw new UnsupportedOperationException("Unimplemented method 'deleteStudent'");
    // }

    // @Override
    // public StudentResponseList fetchAllStudents() {
    //     // TODO Auto-generated method stub
    //     throw new UnsupportedOperationException("Unimplemented method 'fetchAllStudents'");
    // }

    

}
