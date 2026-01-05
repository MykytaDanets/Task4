package com.example.demo.controller;

import com.example.demo.model.Person;
import com.example.demo.model.Student;
import com.example.demo.model.Teacher;
import com.example.demo.repository.PersonRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/persons")
public class PersonController {

    @Autowired
    private PersonRepository repository;

    @GetMapping
    public List<Person> getAllPersons() {
        return repository.getAll();
    }

    @PostMapping
    public String addPerson(@RequestBody Map<String, Object> body) {
        if (body.containsKey("grades") && body.containsKey("subjectsAttended")) {
            Student student = new Student();
            student.setName(getString(body, "name"));
            student.setAge(getInt(body, "age"));
            student.setGrades(getIntArray(body, "grades"));
            student.setSubjectsAttended(getStringArray(body, "subjectsAttended"));
            repository.add(student);
            return "Student added: " + student.getName();

        } else if (body.containsKey("salary") && body.containsKey("subjectsTaught")) {
            Teacher teacher = new Teacher();
            teacher.setName(getString(body, "name"));
            teacher.setAge(getInt(body, "age"));
            teacher.setSalary(getDouble(body, "salary"));
            teacher.setSubjectsTaught(getStringArray(body, "subjectsTaught"));
            repository.add(teacher);
            return "Teacher added: " + teacher.getName();

        } else {
            Person person = new Person();
            person.setName(getString(body, "name"));
            person.setAge(getInt(body, "age"));
            repository.add(person);
            return "Person added: " + person.getName();
        }
    }

    @DeleteMapping("/{name}")
    public String removePerson(@PathVariable String name) {
        boolean removed = repository.remove(name);
        return removed ? "Removed all entities with name: " + name : "Entity not found: " + name;
    }

    private String getString(Map<String, Object> body, String key) {
        Object val = body.get(key);
        return val == null ? null : val.toString();
    }

    private int getInt(Map<String, Object> body, String key) {
        Object val = body.get(key);
        return val instanceof Number ? ((Number) val).intValue() : Integer.parseInt(val.toString());
    }

    private double getDouble(Map<String, Object> body, String key) {
        Object val = body.get(key);
        return val instanceof Number ? ((Number) val).doubleValue() : Double.parseDouble(val.toString());
    }

    private int[] getIntArray(Map<String, Object> body, String key) {
        return ((List<?>) body.get(key)).stream()
                .mapToInt(o -> ((Number) o).intValue())
                .toArray();
    }

    private String[] getStringArray(Map<String, Object> body, String key) {
        return ((List<?>) body.get(key)).stream()
                .map(Object::toString)
                .toArray(String[]::new);
    }
}
