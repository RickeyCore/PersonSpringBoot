package com.example.demo.controller;

import com.example.demo.model.PersonRequest;
import com.example.demo.service.PersonServiceImpl;
import com.example.demo.sort.SortingOrder;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import com.example.demo.model.Person;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class PersonController {

    private final PersonServiceImpl personServiceImpl;

    @GetMapping("/persons/{id}")
    public ResponseEntity<Person> getPersonById(@Positive(message = "id должен быть больше 0") @PathVariable Long id) {
        var resp = personServiceImpl.getPersonById(id);
        return ResponseEntity.ok().body(resp);
    }

    @PostMapping("/person")
    public ResponseEntity<PersonRequest> createPerson(@Valid @RequestBody Person person) {
        PersonRequest personRequest = new PersonRequest(person.getId(), person.getName(), person.getAge(), person.getEmail());
        personServiceImpl.addPerson(person);
        return ResponseEntity.ok().body(personRequest);
    }


    @GetMapping("/persons")
    public ResponseEntity<List<Person>> getAllPersons() {
        return ResponseEntity.ok().body(personServiceImpl.getAllPersons());
    }

    @GetMapping("/persons/sort")
    public ResponseEntity<List<Person>> getAllPersonsSort(@RequestParam(value = "sort", required = false, defaultValue = "ASC") SortingOrder sort) {
        return ResponseEntity.ok().body(personServiceImpl.getAllPersonsSorted(sort));
    }

    @GetMapping("/person/{email}")
    public ResponseEntity<Person> getPersonByEmail(@PathVariable String email) {
        return ResponseEntity.ok(personServiceImpl.getByEmail(email));
    }
}
