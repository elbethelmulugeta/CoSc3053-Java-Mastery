package edu.haramaya.cosc3053.day14;

import java.util.List;
import java.util.function.Predicate;

public class LambdaDemo {

    public static void main(String[] args) {

        // Create a list of numbers
        List<Integer> nums = List.of(12, 45, 68, 23, 90, 11);

        // Check whether a number is even
        Predicate<Integer> isEven = n -> n % 2 == 0;

        // Print even numbers
        System.out.print("Even Numbers: ");

        nums.stream()
            .filter(isEven)
            .forEach(n -> System.out.print(n + " "));

        System.out.println();
    }
}