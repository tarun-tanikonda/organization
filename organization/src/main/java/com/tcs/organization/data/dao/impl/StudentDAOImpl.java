package com.tcs.organization.data.dao.impl;

import org.springframework.stereotype.Repository;

import com.tcs.organization.data.dao.StudentDAO;
import com.tcs.organization.data.entity.StudentEntity;
import com.tcs.organization.data.repository.StudentRepository;
import com.tcs.organization.exception.StudentException;

@Repository
public class StudentDAOImpl implements StudentDAO{

    private StudentRepository studentRepository;

    public StudentDAOImpl (StudentRepository studentRepository){
        this.studentRepository=studentRepository;
    }

    @Override
    public StudentEntity createStudent(StudentEntity studentEntity) throws StudentException {
        try {
            StudentEntity oldStudentEntity = studentRepository.findByEmailIdAndEndDtIsNull(studentEntity.getEmailId());

            if(oldStudentEntity!=null){
                throw new StudentException("Student Already Exixts in DB", 1200);
            }
            else{
                studentEntity = studentRepository.save(studentEntity);
            }
            return studentEntity;

        } 
        catch(StudentException ex){
            throw ex;
        }
        catch (Exception e) {
            throw new StudentException("Error occured while creating student", 1999);
        }
    }

    @Override
    public StudentEntity fetchStudent(StudentEntity studentEntity) throws StudentException {
        try {
            studentEntity = studentRepository.findByEmailIdAndEndDtIsNull(studentEntity.getEmailId());
            if(studentEntity==null){
                throw new StudentException("Student not found", 2999);
            }
            else{
                return studentEntity;
            }
        } 
        catch (StudentException ex) {
            throw ex;
        }
        catch(Exception e){
            throw new StudentException("Error occured while fetching student details ", 8888);
        }
    }

    // @Override
    // public StudentEntity updateStudent(StudentEntity studentEntity) throws StudentException {
    //     // TODO Auto-generated method stub
    //     throw new UnsupportedOperationException("Unimplemented method 'updateStudent'");
    // }

    // @Override
    // public boolean deleteStudent(StudentEntity studentEntity) throws StudentException {
    //     // TODO Auto-generated method stub
    //     throw new UnsupportedOperationException("Unimplemented method 'deleteStudent'");
    // }

    // @Override
    // public List<StudentEntity> fetchAllStudents() throws StudentException {
    //     // TODO Auto-generated method stub
    //     throw new UnsupportedOperationException("Unimplemented method 'fetchAllStudents'");
    // }

}
