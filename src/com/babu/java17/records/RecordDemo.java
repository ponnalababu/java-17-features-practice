package com.babu.java17.records;

import java.util.List;

// 1. Basic Record: Automatically generates private final fields,
// canonical constructor, getters (id(), title(), price()), equals(), hashCode(), and toString().
record Book(int id, String title, double price) {

    // 2. Compact Constructor for validation (no parameter list needed)
    public Book {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Book title cannot be blank");
        }
        if (price < 0) {
            throw new IllegalArgumentException("Price cannot be negative");
        }
    }

    // 3. Custom instance method inside a record
    public String formattedSummary() {
        return String.format("[%d] %s - Rs. %.2f", id, title, price);
    }
}

public class RecordDemo {

    public static void main(String[] args) {
        Book b1 = new Book(101, "Effective Java", 550.00);
        Book b2 = new Book(101, "Effective Java", 550.00);
        Book b3 = new Book(102, "Spring Boot in Action", 620.00);

        // Accessing auto-generated getter methods (field name without 'get')
        System.out.println("Title: " + b1.title());
        System.out.println("Summary: " + b1.formattedSummary());

        // Auto-generated toString()
        System.out.println("toString: " + b1);

        // Auto-generated equals() and hashCode() compare values, not memory references
        System.out.println("b1 equals b2: " + b1.equals(b2));
        System.out.println("b1 equals b3: " + b1.equals(b3));

        // Using Records cleanly with Java Streams
        List<Book> catalog = List.of(b1, b3);
        System.out.println("\n--- Books Above Rs. 600 ---");
        catalog.stream()
               .filter(book -> book.price() > 600)
               .forEach(book -> System.out.println(book.formattedSummary()));
    }
}

