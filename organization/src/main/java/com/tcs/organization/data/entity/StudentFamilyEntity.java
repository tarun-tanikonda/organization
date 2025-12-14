package com.tcs.organization.data.entity;

import java.io.Serializable;
import java.sql.Timestamp;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "student_family")
public class StudentFamilyEntity implements Serializable{
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    @Column(name = "std_family_id")
    private long stdFamilyId;

    @ManyToOne
    @JoinColumn(name = "student_id")
    private StudentEntity studentEntity;

    @OneToMany(mappedBy = "studentFamilyEntity")
    private List<StudentDepartmentMappingEntity> studentDepartmentMappingEntities;

    @Column(name = "std_father_name", nullable = false)
    private String stdFatherName;

    @Column(name = "std_mother_name", nullable = false)
    private String stdMotherName;

    @Column(name="create_user", nullable = false)
    private String createUser;

    @Column(name="last_updated_user", nullable = false)
    private String lastUpdatedUser;

    @Column(name="create_ts", nullable = false, insertable = false, columnDefinition = "TIMESTAMP DEFAULT CURRENT_TIMESTAMP")
    private Timestamp createTs;

    @Column(name="last_updated_ts", nullable = false, insertable = false, columnDefinition = "TIMESTAMP DEFAULT CURRENT_TIMESTAMP")
    private Timestamp lastUpdatedTs;

    @Column(name="end_dt", nullable = true)
    private Timestamp endDt;

    public long getStdFamilyId() {
        return stdFamilyId;
    }

    public void setStdFamilyId(long stdFamilyId) {
        this.stdFamilyId = stdFamilyId;
    }

    public StudentEntity getStudentEntity() {
        return studentEntity;
    }

    public void setStudentEntity(StudentEntity studentEntity) {
        this.studentEntity = studentEntity;
    }

    public List<StudentDepartmentMappingEntity> getStudentDepartmentMappingEntities() {
        return studentDepartmentMappingEntities;
    }

    public void setStudentDepartmentMappingEntities(List<StudentDepartmentMappingEntity> studentDepartmentMappingEntities) {
        this.studentDepartmentMappingEntities = studentDepartmentMappingEntities;
    }

    public String getStdFatherName() {
        return stdFatherName;
    }

    public void setStdFatherName(String stdFatherName) {
        this.stdFatherName = stdFatherName;
    }

    public String getStdMotherName() {
        return stdMotherName;
    }

    public void setStdMotherName(String stdMotherName) {
        this.stdMotherName = stdMotherName;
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
