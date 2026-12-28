package org.example;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

public class Main {
    public static void main(String[] args) {
        List<Person> people = new ArrayList<>();
        people.add(new Employee("John", "Lennon", "Musician", 27045.78));
        people.add(new Employee("George", "Harrison", "Guitarist", 50000.00));
        people.add(new Student("Ringo", "Starr", 2.50));
        people.add(new Student("Paul", "McCartney", 3.40));
        people.add(new Student("Yoko", "Ono", 2.67));

        Collections.sort(people);
        printData(people);
    }

    public static void printData(Iterable<Person> people) {
        for (Person person : people) {
            System.out.printf(Locale.US, "%s earns %.2f tenge%n", person, person.getPaymentAmount());
        }
    }
}
