package com.mikaelfrancoeur.ignore_jackson_field.person;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonUnwrapped;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping
public class PersonController {

    @GetMapping("/person")
    Person getPerson() {
        return Persons.popa();
    }

    @GetMapping("/personExternal")
    NoDateOfBirth<Person> getPersonExternal() {
        return new NoDateOfBirth<>(Persons.popa());
    }

    record NoDateOfBirth<T>(
            @JsonIgnoreProperties("dateOfBirth")
            @JsonUnwrapped T t
    ) {
    }
}
