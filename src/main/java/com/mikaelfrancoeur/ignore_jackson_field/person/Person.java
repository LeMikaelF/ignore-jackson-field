package com.mikaelfrancoeur.ignore_jackson_field.person;

import java.time.LocalDate;
import java.time.OffsetDateTime;

public record Person(
        LocalDate dateOfBirth,
        String name,
        String address
) {
}
