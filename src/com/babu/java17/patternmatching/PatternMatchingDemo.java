package com.babu.java17.patternmatching;

public class PatternMatchingDemo {

    public static void main(String[] args) {
        printDetails("Java 17 LTS");
        printDetails(42);
        printDetails(99.95);
    }

    static void printDetails(Object obj) {
        // Old way required: if (obj instanceof String) { String s = (String) obj; ... }
        // Java 17 pattern variable 's' is declared and scoped automatically when true
        if (obj instanceof String s && !s.isBlank()) {
            System.out.println("String (length " + s.length() + "): " + s.toUpperCase());
        } else if (obj instanceof Integer i) {
            System.out.println("Integer squared: " + (i * i));
        } else {
            System.out.println("Other type: " + obj);
        }
    }
}

