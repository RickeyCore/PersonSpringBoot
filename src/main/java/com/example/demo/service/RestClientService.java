package com.example.demo.service;

import com.example.demo.model.Person;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@RequiredArgsConstructor
@Service
public class RestClientService {

    private final RestClient restClient;

    public Person getPostById(Long id) {
        return restClient.get()
                .uri("/rest/client/persons/{id}", id)
                .retrieve()
                .body(Person.class);
    }

    public String getString () {
        return restClient.get()
                .uri("/v1/jopa/poshelNahuy")
                .retrieve()
                .body(String.class);
    }

    public void createPost(Person person) {
        restClient.post()
                .contentType(MediaType.APPLICATION_JSON)
                .body(person)
                .retrieve()
                .toBodilessEntity();
    }

    public void updatePost(Person person) {
        restClient.put()
                .contentType(MediaType.APPLICATION_JSON)
                .body(person)
                .retrieve()
                .toBodilessEntity();
    }

    public void deletePostById(Long id) {
        restClient.delete()
                .uri("/rest/client/persons/{id}", id)
                .retrieve()
                .toBodilessEntity();
    }
}
