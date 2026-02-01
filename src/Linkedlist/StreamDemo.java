package Linkedlist;

import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class StreamDemo {

    public static void main(String[] args) {

        // Create a list of integers
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8);

        // Stream operation: filter even numbers, square them, collect into Set
        Set<Integer> res = numbers.stream()
                .filter(number -> number % 2 == 0)   // get even numbers only
                .map(number -> number * number)      // square the numbers
                .collect(Collectors.toSet());        // collect into Set

        // Print result
        System.out.println(res);
    }
}
