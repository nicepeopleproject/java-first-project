package org.example;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<Integer> numbers = new ArrayList<>();

        for(int i=0;i<4;i++)
            numbers.add(Integer.parseInt(scanner.nextLine()));
        System.out.println("Максимальное число: "+Collections.max(numbers));  

    }
}