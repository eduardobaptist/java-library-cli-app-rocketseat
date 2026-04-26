package edu.rocketseatjava.library;

import java.time.LocalDate;
import java.util.concurrent.atomic.AtomicInteger;

public class Book {
    private static final AtomicInteger counter = new AtomicInteger(0);
    private final Integer id = counter.incrementAndGet();
    private String title;
    private Author author;
    private boolean isAvailable = true;
    private final LocalDate createdAt = LocalDate.now();
    private LocalDate updatedAt = null;

    public Book(String title, Author author) {
        this.title = title;
        this.author = author;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void setAvailable(boolean available) {
        isAvailable = available;
        this.updatedAt = LocalDate.now();
    }

    public Author getAuthor() {
        return author;
    }

    public void setAuthor(Author author) {
        this.author = author;
        this.updatedAt = LocalDate.now();
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
        this.updatedAt = LocalDate.now();
    }

    public Integer getId() {
        return id;
    }

    public LocalDate getCreatedAt() {
        return createdAt;
    }

    public LocalDate getUpdatedAt() {
        return updatedAt;
    }
}
