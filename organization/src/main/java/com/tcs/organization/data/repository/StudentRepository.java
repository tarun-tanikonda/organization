package com.tcs.organization.data.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.tcs.organization.data.entity.StudentEntity;

public interface StudentRepository extends JpaRepository<StudentEntity,Long> {

    StudentEntity findByEmailIdAndEndDtIsNull(String emailId);

}
