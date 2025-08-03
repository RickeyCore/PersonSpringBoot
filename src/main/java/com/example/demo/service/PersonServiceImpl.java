package com.example.demo.service;

import com.example.demo.exceptions.PersonNotFoundException;
import com.example.demo.model.Person;
import com.example.demo.sort.SortingOrder;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeansException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.config.BeanPostProcessor;
import org.springframework.boot.autoconfigure.data.web.SpringDataWebProperties;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PersonServiceImpl {

    private final PersonRepository personRepository;

    @Autowired
    public PersonServiceImpl(PersonRepository personRepository) {
        this.personRepository = personRepository;
    }

    public Person getPersonById(Long id) {
        return personRepository.findById(id).orElseThrow(() -> new PersonNotFoundException("Пацаны, пиздец твой айди: " + id + " нихуя не нашёл"));
    }


    public void addPerson(Person person) {
        personRepository.save(person);
    }


    public List<Person> getAllPersons() {
        return personRepository.findAll();
    }

    public List<Person> getAllPersonsSorted(SortingOrder sort) {
        return personRepository.findAll(Sort.by(Sort.Direction.valueOf(sort.name()), "id"));
    }

    public Person getByEmail(String email) {
        return personRepository.findByEmail(email)
                .orElseThrow(() -> new PersonNotFoundException("Чел с такой почтой: "+ email+" не был найден"));
    }
}
