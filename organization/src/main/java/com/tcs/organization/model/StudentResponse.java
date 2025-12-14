package com.tcs.organization.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.tcs.organization.data.entity.StudentEntity;

@JsonInclude(JsonInclude.Include.NON_EMPTY)
public class StudentResponse extends OrganizationResponse {

    private Long studentId;
    private String studentName;
    private Long age;
    private String emailId;

    public Long getStudentId() {
        return studentId;
    }

    public void setStudentId(Long studentId) {
        this.studentId = studentId;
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

    public static StudentResponse copyFromStudentEntity(StudentEntity studentEntity) {
        StudentResponse studentResponse = new StudentResponse();
        studentResponse.setStudentId(studentEntity.getStudentId());
        studentResponse.setStudentName(studentEntity.getStudentName());
        studentResponse.setAge(studentEntity.getAge());
        studentResponse.setEmailId(studentEntity.getEmailId());
        studentResponse.setCreateUser(studentEntity.getCreateUser());
        studentResponse.setLastUpdatedUser(studentEntity.getLastUpdatedUser());
        return studentResponse;
    }

}
