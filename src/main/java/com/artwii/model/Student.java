package com.artwii.model;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import javax.persistence.*;

@Entity
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String email;
    private LocalDate birth_date;

    public Student() {

    }

    public Student(String name, String email, LocalDate birth_date) {
        this.name = name;
        this.email = email;
        this.birth_date = birth_date;
    }

    @Override
    public String toString() {
        DateTimeFormatter BR = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        return "Nome: " + name + " | Email: " + email + " | Data de nascimento: " + birth_date.format(BR) + " | Código: " + id;
    }

    public Long getId() {
        return this.id;
    }

    public String getName() {
        return this.name;
    }

    public String getEmail() {
        return this.email;
    }

    public LocalDate getBirthDate() {
        return this.birth_date;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setBirthDate(LocalDate birth_date) {
        this.birth_date = birth_date;
    }
}
