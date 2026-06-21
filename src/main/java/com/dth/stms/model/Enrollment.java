package com.dth.stms.model;

import jakarta.persistence.*;

import java.time.LocalDateTime;


@Entity
@Table(name = "enrollment")
public class Enrollment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "student_id", nullable = false)
    private Students student;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "course_id", nullable = false)
    private Courses course;


    @Column(nullable = false)
    private LocalDateTime enrolledDate = LocalDateTime.now();

    public Long getId() {
        return this.id;
    }

    public void setId(final Long id) {
        this.id = id;
    }

    public Students getStudent() {
        return this.student;
    }

    public void setStudent(final Students student) {
        this.student = student;
    }

    public Courses getCourse() {
        return this.course;
    }

    public void setCourse(final Courses course) {
        this.course = course;
    }

    public LocalDateTime getEnrolledDate() {
        return this.enrolledDate;
    }

    public void setEnrolledDate(final LocalDateTime enrolledDate) {
        this.enrolledDate = enrolledDate;
    }
}
