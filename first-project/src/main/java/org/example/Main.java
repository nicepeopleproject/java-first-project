package org.example;

public class Main {
    public static void main(String[] args) {
        int a = 10, b = 20, c = 8, d = 35;
        int max = a;

        if (b > max) {
            max = b;
        }

        if (c > max) {
            max = c;
        }

        if (d > max) {
            max = d;
        }

        System.out.println("Максимум: " + max);
    }
}
