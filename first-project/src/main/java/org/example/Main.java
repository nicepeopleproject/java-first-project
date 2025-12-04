package org.example;
java.util.Scanner

public class Main {
    public static void main(String[] args) {
/*        int a = -1;
        int b = 2;
        double d = 2.2;
        float f = 2.2f;
        String s = "just-string";
        boolean l = true;
//        System.out.println(a + b);

//        if (a > 0) {
//            System.out.println(a);
//        }else{
//            System.out.println("a<=0");
//        }
//        int i = 0;
//        while(i < 10){
//            System.out.println(i);
//            i++;
//        }

        Human human = new Human(30, 180);
        Human human1 = new Human(29, 179);
        Human baby1 = new Human(55);


        System.out.println(baby1.olderThan18());
        System.out.println(human.getAge());
 */
        Scanner scanner = new Scanner();
        int maxValue = 0;

        for (int i = 0; i < 4; i++) {
            int x = scanner.nextInt();
            if (x > maxValue) {
                maxValue = x;
            }
        }
        System.out.println("Наибольшее из 4-х чисел: " + maxValue + ".");

    }
}