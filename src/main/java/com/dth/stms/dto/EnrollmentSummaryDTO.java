package com.dth.stms.dto;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class EnrollmentSummaryDTO {
    private Long studentId;
    private String studentName;
    private String email;
    private int courseCount;
    private BigDecimal totalFee;
    private List<CourseDTO> courseList = new ArrayList<>();

    public Long getStudentId() {
        return this.studentId;
    }

    public void setStudentId(final Long studentId) {
        this.studentId = studentId;
    }

    public String getStudentName() {
        return this.studentName;
    }

    public void setStudentName(final String studentName) {
        this.studentName = studentName;
    }

    public String getEmail() {
        return this.email;
    }

    public void setEmail(final String email) {
        this.email = email;
    }

    public int getCourseCount() {
        return this.courseCount;
    }

    public void setCourseCount(final int courseCount) {
        this.courseCount = courseCount;
    }

    public BigDecimal getTotalFee() {
        return this.totalFee;
    }

    public void setTotalFee(final BigDecimal totalFee) {
        this.totalFee = totalFee;
    }

    public List<CourseDTO> getCourseList() {
        return this.courseList;
    }

    public void setCourseList(final List<CourseDTO> courseList) {
        this.courseList = courseList;
    }
}
