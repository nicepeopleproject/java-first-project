package org.example;

public class Main {
    public static int maxNum(int a, int b, int c, int d) {
        return Math.max(Math.max(a, b), Math.max(c, d));
    }

    public static void main(String[] args) {
        int a = 8;
        int b = 10;
        int c = 7;
        int d = 9;

        int max = maxNum(a, b, c, d);

        System.out.println("Максимум: " + max);
    }
}