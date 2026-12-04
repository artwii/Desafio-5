package com.artwii.model;

import javax.persistence.*;

@Entity 
public class Course {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String description;
    private Integer total_hours;

    public Course() {

    }

    public Course(String name, String description, Integer total_hours) {
        this.name = name;
        this.description = description;
        this.total_hours = total_hours;
    }

    @Override
    public String toString() {
        return "Nome: " + name + " | Descrição: " + description + " | Carga horária: " + total_hours + "h | Código: " + id;
    }

    public Long getId() {
        return this.id;
    }
    public String getName() {
        return this.name;
    }
    public String getDescription() {
        return this.description;
    }
    public Integer getTotalHours() {
        return this.total_hours;
    }

    public void setName(String name) {
        this.name = name;
    }
    public void setDescription(String description) {
        this.description = description;
    }
    public void setTotalHours(Integer total_hours) {
        this.total_hours = total_hours;
    }
}
