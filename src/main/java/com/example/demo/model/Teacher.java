package com.example.demo.model;

import jakarta.persistence.*;
import java.util.List;

@Entity
@DiscriminatorValue("TEACHER")
public class Teacher extends Person {

    private double salary;

    @ElementCollection
    private List<String> subjectsTaught;

    public Teacher() {}

    public Teacher(String name, int age, double salary, List<String> subjectsTaught) {
        super(name, age);
        this.salary = salary;
        this.subjectsTaught = subjectsTaught;
    }

    public double getSalary() { return salary; }
    public void setSalary(double salary) { this.salary = salary; }

    public List<String> getSubjectsTaught() { return subjectsTaught; }
    public void setSubjectsTaught(List<String> subjectsTaught) { this.subjectsTaught = subjectsTaught; }
}
