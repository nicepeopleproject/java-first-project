import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Введите четыре целых числа:");
        System.out.print("Первое число: ");
        int a = scanner.nextInt();
        System.out.print("Второе число: ");
        int b = scanner.nextInt();
        System.out.print("Третье число: ");
        int c = scanner.nextInt();
        System.out.print("Четвёртое число: ");
        int d = scanner.nextInt();

        int max = a;
        if (b > max) max = b;
        if (c > max) max = c;
        if (d > max) max = d;

        System.out.println("\nМаксимальное число: " + max);
        scanner.close();
    }
}