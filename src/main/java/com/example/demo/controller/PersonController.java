package com.example.demo.controller;

import com.example.demo.model.Person;
import com.example.demo.repository.PersonRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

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
    public String addPerson(@RequestBody Person person) {
        repository.add(person);
        return "Person added: " + person.getName();
    }

    @DeleteMapping("/{name}")
    public String removePerson(@PathVariable String name) {
        boolean removed = repository.remove(name);
        return removed ? "Person removed: " + name : "Person not found: " + name;
    }
}
