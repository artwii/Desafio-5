package com.artwii.model;

import java.time.LocalDate;

import javax.persistence.*;

@Entity
public class Registration {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate registration_date;

    public Registration() {

    }

    public Registration(LocalDate registration_date) {
        this.registration_date = registration_date;
    }

    @ManyToOne
    @JoinColumn(name = "student_id")
    private Student student;

    @ManyToOne
    @JoinColumn(name = "course_id")
    private Course course;

    public Long getId() {
        return this.id;
    }
    public LocalDate getRegistrationDate() {
        return this.registration_date;
    }

    public void setRegistrationDate(LocalDate registration_date) {
        this.registration_date = registration_date;
    }
    public void setStudent(Student student) {
        this.student = student;
    }
    public void setCourse(Course course) {
        this.course = course;
    }
}
