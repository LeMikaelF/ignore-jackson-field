package com.mikaelfrancoeur.ignore_jackson_field.person;

import java.time.LocalDate;

class Persons {

    static Person popa() {
        return new Person(
                LocalDate.of(1945, 1, 1),
                "Ti-Mé Paré",
                "123 rue Larue"
        );
    }
}
