package org.example;

public class Main {
    public static void main(String[] args) {
        int a = -1;
        int b = 2;
        double d = 2.2;
        float f = 2.2f;
        String s = "just-string";
        boolean l = true;
        Human human = new Human(30, 180);
        Human human1 = new Human(29, 179);
        Human baby1 = new Human(55);
        System.out.println(baby1.olderThan18());
        System.out.println(human.getAge());

        int n1 = 15;
        int n2 = 42;
        int n3 = 27;
        int n4 = 35;
        int max = findMax(n1, n2, n3, n4);
        System.out.println("Максимальное число: " + max);

        public static int findMax(int a, int b, int c, int d) {
            return Math.max(Math.max(a, b), Math.max(c, d));
        }
    }
}