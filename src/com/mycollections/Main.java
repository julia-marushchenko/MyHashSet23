/**
 *  Java program to store numbers using HashSet instance.
 */

package com.mycollections;

import java.util.HashSet;
import java.util.Set;
import java.util.TreeSet;

/**
 *  Main class.
 */
public class Main {

    // JVM entry point.
    public static void main(String[] args) {

        // Create an instance of Set.
        Set<Double> numbers = new HashSet<>();

        // Add numbers with float type.
        numbers.add(2.1);
        numbers.add(7.9);
        numbers.add(6.5);
        numbers.add(3.0);
        numbers.add(3.5);
        numbers.add(1.76);
        numbers.add(2.21);
        numbers.add(0.9);

        // Printing numbers from the collection to the console.
        System.out.println(numbers); // Output: [0.9, 7.9, 3.0, 6.5, 2.21, 3.5, 2.1, 1.76]

        // Delete.
        numbers.remove(1.76);

        // Printing numbers from the collection to the console.
        System.out.println(numbers); // Output: [0.9, 7.9, 3.0, 6.5, 2.21, 3.5, 2.1]

        // Clear.
        numbers.clear();

    }
}