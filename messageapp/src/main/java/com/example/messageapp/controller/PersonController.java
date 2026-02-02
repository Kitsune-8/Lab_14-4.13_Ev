package com.example.messageapp.controller;

import com.example.messageapp.dto.Person;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

@RestController
@RequestMapping("/person")
public class PersonController {

    private final List<Person> persons = new ArrayList<>();
    private final AtomicInteger idCounter = new AtomicInteger(1);

    // Инициализация
    public PersonController() {
        persons.add(new Person(idCounter.getAndIncrement(), "Ян", "Сергеевич", "Ушаков",
                LocalDate.of(1990, 11, 8)));
        persons.add(new Person(idCounter.getAndIncrement(), "Александра", "Петровна", "Василькова",
                LocalDate.of(1997, 8, 22)));
    }

    @GetMapping
    public List<Person> getAllPersons() {
        return persons;
    }

    @GetMapping("/{id}")
    public Person getPersonById(@PathVariable int id) {
        for (Person person : persons) {
            if (person.getId() == id) {
                return person;
            }
        }
        return null;
    }

    @PostMapping
    public Person addPerson(@RequestBody Person person) {
        person.setId(idCounter.getAndIncrement());
        persons.add(person);
        return person;
    }

    @PutMapping("/{id}")
    public Person updatePerson(@PathVariable int id, @RequestBody Person updatedPerson) {
        for (int i = 0; i < persons.size(); i++) {
            if (persons.get(i).getId() == id) {
                updatedPerson.setId(id);
                persons.set(i, updatedPerson);
                return updatedPerson;
            }
        }
        return null;
    }

    @DeleteMapping("/{id}")
    public String deletePerson(@PathVariable int id) {
        persons.removeIf(person -> person.getId() == id);
        return "Person with id " + id + " deleted";
    }
}