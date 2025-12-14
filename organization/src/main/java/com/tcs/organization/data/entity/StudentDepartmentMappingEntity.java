package com.tcs.organization.data.entity;

import java.io.Serializable;
import java.sql.Timestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "student_department_mapping")
public class StudentDepartmentMappingEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    @Column(name = "student_department_mapping_id")
    private long studentDepartmentMappingId;

    @ManyToOne
    @JoinColumn(name = "student_id")
    private StudentEntity studentEntity;

    @ManyToOne
    @JoinColumn(name = "department_id")
    private DepartmentEntity departmentEntity;

    @ManyToOne
    @JoinColumn(name = "student_family_id")
    private StudentFamilyEntity studentFamilyEntity;

    @Column(name = "create_user", nullable = false)
    private String createUser;

    @Column(name = "last_updated_user", nullable = false)
    private String lastUpdatedUser;

    @Column(name = "create_ts", nullable = false, insertable = false, columnDefinition = "TIMESTAMP DEFAULT CURRENT_TIMESTAMP")
    private Timestamp createTs;

    @Column(name = "last_updated_ts", nullable = false, insertable = false, columnDefinition = "TIMESTAMP DEFAULT CURRENT_TIMESTAMP")
    private Timestamp lastUpdatedTs;

    @Column(name = "end_dt", nullable = true)
    private Timestamp endDt;

    public long getStudentDepartmentMappingId() {
        return studentDepartmentMappingId;
    }

    public void setStudentDepartmentMappingId(long studentDepartmentMappingId) {
        this.studentDepartmentMappingId = studentDepartmentMappingId;
    }

    public StudentEntity getStudentEntity() {
        return studentEntity;
    }

    public void setStudentEntity(StudentEntity studentEntity) {
        this.studentEntity = studentEntity;
    }

    public DepartmentEntity getDepartmentEntity() {
        return departmentEntity;
    }

    public void setDepartmentEntity(DepartmentEntity departmentEntity) {
        this.departmentEntity = departmentEntity;
    }

    public StudentFamilyEntity getStudentFamilyEntity() {
        return studentFamilyEntity;
    }

    public void setStudentFamilyEntity(StudentFamilyEntity studentFamilyEntity) {
        this.studentFamilyEntity = studentFamilyEntity;
    }

    public String getCreateUser() {
        return createUser;
    }

    public void setCreateUser(String createUser) {
        this.createUser = createUser;
    }

    public String getLastUpdatedUser() {
        return lastUpdatedUser;
    }

    public void setLastUpdatedUser(String lastUpdatedUser) {
        this.lastUpdatedUser = lastUpdatedUser;
    }

    public Timestamp getCreateTs() {
        return createTs;
    }

    public void setCreateTs(Timestamp createTs) {
        this.createTs = createTs;
    }

    public Timestamp getLastUpdatedTs() {
        return lastUpdatedTs;
    }

    public void setLastUpdatedTs(Timestamp lastUpdatedTs) {
        this.lastUpdatedTs = lastUpdatedTs;
    }

    public Timestamp getEndDt() {
        return endDt;
    }

    public void setEndDt(Timestamp endDt) {
        this.endDt = endDt;
    }

}
