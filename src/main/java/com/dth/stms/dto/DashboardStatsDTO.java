package com.dth.stms.dto;

public class DashboardStatsDTO {
    private long totalStudents;
    private long totalCourses;
    private String topPerformingCourse;
    private long studentsEnrolledThisMonth;

    public long getStudentsEnrolledThisMonth() {
        return this.studentsEnrolledThisMonth;
    }

    public void setStudentsEnrolledThisMonth(final long studentsEnrolledThisMonth) {
        this.studentsEnrolledThisMonth = studentsEnrolledThisMonth;
    }

    public long getTotalStudents() {
        return this.totalStudents;
    }

    public void setTotalStudents(final long totalStudents) {
        this.totalStudents = totalStudents;
    }

    public long getTotalCourses() {
        return this.totalCourses;
    }

    public void setTotalCourses(final long totalCourses) {
        this.totalCourses = totalCourses;
    }

    public String getTopPerformingCourse() {
        return this.topPerformingCourse;
    }

    public void setTopPerformingCourse(final String topPerformingCourse) {
        this.topPerformingCourse = topPerformingCourse;
    }



}
