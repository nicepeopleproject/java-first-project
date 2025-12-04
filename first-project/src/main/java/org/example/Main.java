package org.example;

public class Main {
    public static void main(String[] args) {
        int a = -1;
        int b = 3213;
        int c = 0;
        int d = -44;
        int max = a;

        if (max < b) {
            max = b;
        }

        if (max < c) {
            max = c;
        }

        if (max < d) {
            max = d;
        }

        System.out.println(max);

    }
}