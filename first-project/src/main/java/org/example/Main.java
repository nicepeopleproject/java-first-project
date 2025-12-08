package org.example;

public class Main {
    public static void main(String[] args) {
        int a = -1;
        int b = 2;
        int c = 11;
        int d = -4;

        int max = a;
        if (b > max) max = b;
        if (c > max) max = c;
        if (d > max) max = d;

        System.out.println(max);
    }
}