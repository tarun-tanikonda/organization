package com.tcs.organization.model;

import java.util.ArrayList;
import java.util.List;

import com.tcs.organization.data.entity.StudentEntity;

public class StudentRequest extends OrganizationRequest {

    private String studentName;
    private Long age;
    private String emailId;
    private String oldEmailId;

    public String getOldEmailId() {
        return oldEmailId;
    }

    public void setOldEmailId(String oldEmailId) {
        this.oldEmailId = oldEmailId;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public Long getAge() {
        return age;
    }

    public void setAge(Long age) {
        this.age = age;
    }

    public String getEmailId() {
        return emailId;
    }

    public void setEmailId(String emailId) {
        this.emailId = emailId;
    }

    public static StudentEntity copyTOStudentEntity(StudentRequest studentRequest) {
        StudentEntity studentEntity = new StudentEntity();
        studentEntity.setStudentName(studentRequest.getStudentName());
        studentEntity.setAge(studentRequest.getAge());
        studentEntity.setEmailId(studentRequest.getEmailId());
        studentEntity.setCreateUser(studentRequest.getCreateUser());
        studentEntity.setLastUpdatedUser(studentRequest.getLastUpdatedUser());
        return studentEntity;
    }

    public static List<Error> validateCreateStudentRequest (StudentRequest studentRequest){
        List<Error> errorList = new ArrayList<>();
        if(null == studentRequest.getStudentName()){
            Error error = new Error();
            error.setErrorMessage("student name can not be null");
            error.setErrorCode(1050);
        }

        if(0 == studentRequest.getAge()){
            Error error = new Error();
            error.setErrorMessage("age can not be null");
            error.setErrorCode(1051);
        }

        if(null == studentRequest.getEmailId()){
            Error error = new Error();
            error.setErrorMessage("email id can not be null");
            error.setErrorCode(1052);
        }

        if(null == studentRequest.getCreateUser()){
            Error error = new Error();
            error.setErrorMessage("create user can not be null");
            error.setErrorCode(1053);
        }

        if(null == studentRequest.getLastUpdatedUser()){
            Error error = new Error();
            error.setErrorMessage("last updated user can not be null");
            error.setErrorCode(1054);
        }
        return errorList;
    }

    public static List<Error> validateUpdateStudentRequest(StudentRequest studentRequest){
        List<Error> errorList = new ArrayList<>();
        if(null==studentRequest.getOldEmailId()){
            Error error = new Error();
            error.setErrorMessage("old email id can not be null");
            error.setErrorCode(999);
        }
        if(null == studentRequest.getStudentName()){
            Error error = new Error();
            error.setErrorMessage("student name can not be null");
            error.setErrorCode(1050);
        }

        if(0 == studentRequest.getAge()){
            Error error = new Error();
            error.setErrorMessage("age can not be null");
            error.setErrorCode(1051);
        }

        if(null == studentRequest.getEmailId()){
            Error error = new Error();
            error.setErrorMessage("email id can not be null");
            error.setErrorCode(1052);
        }
        if(null == studentRequest.getLastUpdatedUser()){
            Error error = new Error();
            error.setErrorMessage("last updated user can not be null");
            error.setErrorCode(1054);
        }
        return errorList;
    }

    public static List<Error> validateFetechStudent(StudentRequest studentRequest){
        List<Error> errorList = new ArrayList<>();
        if(null == studentRequest.getEmailId()){
            Error error = new Error();
            error.setErrorMessage("email id can not be null");
            error.setErrorCode(1052);
        }
        return errorList;
    }

}
