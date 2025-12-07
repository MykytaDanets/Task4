package com.example.demo.repository;

import com.example.demo.model.Person;
import com.example.demo.model.Student;
import com.example.demo.model.Teacher;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class PersonRepository {
    private final List<Person> persons = new ArrayList<>();

    public PersonRepository() {
        persons.add(new Student("Annie", 20, new int[]{50, 75, 88}, new String[]{"Math", "Physics"}));
        persons.add(new Student("John", 19, new int[]{11, 83, 91}, new String[]{"Math", "Physics"}));
        persons.add(new Teacher("Mr. Bond", 50, 4210.97, new String[]{"Math", "Computer Science"}));
        persons.add(new Teacher("Mrs. Green", 55, 3999.50, new String[]{"History"}));
    }

    public List<Person> getAll() {
        return persons;
    }

    public void add(Person p) {
        persons.add(p);
    }

    public boolean remove(String name) {
        return persons.removeIf(p -> p.getName().equalsIgnoreCase(name));
    }
}
