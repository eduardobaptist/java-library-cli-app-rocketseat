package edu.rocketseatjava.library;

import java.time.LocalDate;
import java.util.concurrent.atomic.AtomicInteger;

public class BookCheckOut {
    private static final AtomicInteger counter = new AtomicInteger(0);
    private final Integer id = counter.incrementAndGet();
    private Book book;
    private String customer;
    private final LocalDate checkoutDate = LocalDate.now();
    private LocalDate returnDate = null;

    public BookCheckOut(Book book, String customer) {
        this.book = book;
        this.customer = customer;
    }

    public Book getBook() {
        return book;
    }

    public void setBook(Book book) {
        this.book = book;
    }

    public String getCustomer() {
        return customer;
    }

    public void setCustomer(String customer) {
        this.customer = customer;
    }

    public Integer getId() {
        return id;
    }

    public LocalDate getCheckoutDate() {
        return checkoutDate;
    }

    public LocalDate getReturnDate() {
        return returnDate;
    }

    public void returnCheckoutBook() {
        this.book.setAvailable(true);
        this.returnDate = LocalDate.now();
    }
}
