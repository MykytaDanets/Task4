package com.example.demo.model;

import java.io.Serializable;
import java.util.Arrays;

public class Student extends Person implements Serializable {
    private int[] grades;
    private String[] subjectsAttended;

    public Student() {
    }

    public Student(String name, int age, int[] grades, String[] subjectsAttended) {
        super(name, age);
        this.grades = grades;
        this.subjectsAttended = subjectsAttended;
    }

    public int[] getGrades() {
        return grades;
    }

    public void setGrades(int[] grades) {
        this.grades = grades;
    }

    public String[] getSubjectsAttended() {
        return subjectsAttended;
    }

    public void setSubjectsAttended(String[] subjectsAttended) {
        this.subjectsAttended = subjectsAttended;
    }

    @Override
    public String toString() {
        return "Student{name=" + getName() + ", age=" + getAge() + ", grades=" + Arrays.toString(grades) + ", subjectsAttended=" + Arrays.toString(subjectsAttended) + "}";
    }
}
