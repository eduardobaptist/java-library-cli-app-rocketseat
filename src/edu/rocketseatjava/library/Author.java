package edu.rocketseatjava.library;

import java.time.LocalDate;
import java.util.concurrent.atomic.AtomicInteger;

public class Author {
    private static final AtomicInteger counter = new AtomicInteger(0);
    private final Integer id = counter.incrementAndGet();
    private String name;
    private LocalDate birthDate;

    public Author(String name, LocalDate birthDate) {
        this.name = name;
        this.birthDate = birthDate;
    }

    public LocalDate getBirthDate() {
        return birthDate;
    }

    public void setBirthDate(LocalDate birthDate) {
        this.birthDate = birthDate;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getId() {
        return id;
    }
}
