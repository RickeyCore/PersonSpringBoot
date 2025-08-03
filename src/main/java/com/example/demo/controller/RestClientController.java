package com.example.demo.controller;

import com.example.demo.model.Person;
import com.example.demo.service.RestClientService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
public class RestClientController {
    private final RestClientService restClientService;

    @GetMapping("{id}")
    public Person getPersonById(@PathVariable("id") Long id) {
        return restClientService.getPostById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public void createPerson(@RequestBody Person person) {
        restClientService.createPost(person);
    }

    @DeleteMapping("{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletePersonById(@PathVariable("id") Long id) {
        restClientService.deletePostById(id);
    }

    @PutMapping
    public void updatePerson(@RequestBody Person person) {
        restClientService.updatePost(person);
    }

    @GetMapping(value = "client")
    public String getString(){
        return restClientService.getString();
    }
}
