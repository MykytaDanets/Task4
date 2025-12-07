package com.example.demo.model;

import java.io.Serializable;
import java.util.Arrays;

public class Teacher extends Person implements Serializable {
    private double salary;
    private String[] subjectsTaught;

    public Teacher() {
    }

    public Teacher(String name, int age, double salary, String[] subjectsTaught) {
        super(name, age);
        this.salary = salary;
        this.subjectsTaught = subjectsTaught;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public String[] getSubjectsTaught() {
        return subjectsTaught;
    }

    public void setSubjectsTaught(String[] subjectsTaught) {
        this.subjectsTaught = subjectsTaught;
    }

    @Override
    public String toString() {
        return "Teacher{name=" + getName() + ", age=" + getAge() + ", salary=" + salary + ", subjectsTaught=" + Arrays.toString(subjectsTaught) + "}";
    }
}
