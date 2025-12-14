package com.tcs.organization.data.dao;


import com.tcs.organization.data.entity.StudentEntity;
import com.tcs.organization.exception.StudentException;

public interface StudentDAO {

    public StudentEntity createStudent(StudentEntity studentEntity) throws StudentException;

    public StudentEntity fetchStudent(StudentEntity studentEntity) throws StudentException;

    // public StudentEntity updateStudent(StudentEntity studentEntity, String oldEmailId) throws StudentException;

    // public boolean deleteStudent(StudentEntity studentEntity) throws StudentException;

    // public List<StudentEntity> fetchAllStudents() throws StudentException;

}
