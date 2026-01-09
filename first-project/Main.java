import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Введите 4 целых числа: ");
        int first = input.nextInt();
        int second = input.nextInt();
        int third = input.nextInt();
        int fourth = input.nextInt();

        int maximum = first;

        if (second > maximum) {
            maximum = second;
        }
        if (third > maximum) {
            maximum = third;
        }
        if (fourth > maximum) {
            maximum = fourth;
        }

        System.out.println("Максимальное из этих чисел: " + maximum);

        input.close();
    }
}
