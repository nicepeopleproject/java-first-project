package org.example;

import java.util.Collections;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        int max = findMax(List.of(10, 25, 5, 42));
        System.out.println("Максимум: " + max);

    }

    public static int findMax(List<Integer> numbers) {
        if (numbers == null || numbers.isEmpty()) {
            throw new IllegalArgumentException("List must not be empty");
        }
        return Collections.max(numbers);
    }
}