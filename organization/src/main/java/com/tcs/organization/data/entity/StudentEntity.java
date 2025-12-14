package com.tcs.organization.data.entity;

import java.io.Serializable;
import java.sql.Timestamp;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "student")
public class StudentEntity implements Serializable {
    
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    @Column(name = "student_id")
    private Long studentId;

    @OneToMany(mappedBy = "studentEntity")
    private List<StudentFamilyEntity> studentFamilyEntities;

    @OneToMany(mappedBy = "studentEntity")
    private List<StudentDepartmentMappingEntity> studentDepartmentMappingEntities;

    @Column(name = "student_name", nullable = false)
    private String studentName;

    @Column(name = "age", nullable = false)
    private Long age;

    @Column(name = "email_id", nullable = false, unique = true)
    private String emailId;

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
