package org.example;

public class Main {
    public static void main(String[] args) {
        int a = -1;
        int b = 2;
        double d = 2.2;
        float f = 2.2f;
        String s = "just-string";
        boolean l = true;
        int c = 7;
        int e = 3;

        int max = a;

        if (b > max) max = b;
        if (c > max) max = c;
        if (e > max) max = e;

        System.out.println("максимум из четырех целых чисел: " + max);
        
        Human human = new Human(30, 180);
        Human human1 = new Human(29, 179);
        Human baby1 = new Human(55);


        System.out.println(baby1.olderThan18());
        System.out.println(human.getAge());

    }
}