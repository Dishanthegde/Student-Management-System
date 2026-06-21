package com.dth.stms.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

public class CourseDTO {

    private Long id;

    @NotBlank(message = "Course name is required.")
    @Size(max = 150, message = "Max of 150 characters allowed")
    private String courseName;

    @NotBlank(message = "Course code is required.")
    private String courseCode;

    @NotBlank(message = "course duration is required.")
    private String duration;

    @NotNull(message = "Course fee is required")
    private BigDecimal fee;

    @Size(max = 500, message = "max 500 characters are allowed.")
    private String description;

    private boolean active;

    public Long getId() {
        return this.id;
    }

    public void setId(final Long id) {
        this.id = id;
    }

    public boolean isActive() {
        return this.active;
    }

    public void setActive(final boolean active) {
        this.active = active;
    }

    public String getCourseName() {
        return this.courseName;
    }

    public void setCourseName(final String courseName) {
        this.courseName = courseName;
    }

    public String getCourseCode() {
        return this.courseCode;
    }

    public void setCourseCode(final String courseCode) {
        this.courseCode = courseCode;
    }

    public String getDuration() {
        return this.duration;
    }

    public void setDuration(final String duration) {
        this.duration = duration;
    }

    public BigDecimal getFee() {
        return this.fee;
    }

    public void setFee(final BigDecimal fee) {
        this.fee = fee;
    }

    public String getDescription() {
        return this.description;
    }

    public void setDescription(final String description) {
        this.description = description;
    }
}
