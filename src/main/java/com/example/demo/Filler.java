package com.example.demo;

import com.example.demo.model.Person;
import com.example.demo.service.PersonRepository;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Configuration;

@Configuration
@RequiredArgsConstructor
public class Filler {
    private final PersonRepository personRepository;

    @PostConstruct
    private void fillDB() {
        personRepository.save(new Person(null,"Jerry", 20, "Jerry@gmail.com"));
    }


}
