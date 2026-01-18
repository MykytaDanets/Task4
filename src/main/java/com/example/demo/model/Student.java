package com.example.demo.model;

import jakarta.persistence.*;
import java.util.List;

@Entity
@DiscriminatorValue("STUDENT")
public class Student extends Person {

    @ElementCollection
    private List<Integer> grades;

    @ElementCollection
    private List<String> subjectsAttended;

    public Student() {}

    public Student(String name, int age, List<Integer> grades, List<String> subjectsAttended) {
        super(name, age);
        this.grades = grades;
        this.subjectsAttended = subjectsAttended;
    }

    public List<Integer> getGrades() { return grades; }
    public void setGrades(List<Integer> grades) { this.grades = grades; }

    public List<String> getSubjectsAttended() { return subjectsAttended; }
    public void setSubjectsAttended(List<String> subjectsAttended) { this.subjectsAttended = subjectsAttended; }
}
