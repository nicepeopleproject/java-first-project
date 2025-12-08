public class Main {
    public static void main(String[] args) {
        // Задаем четыре числа
        int num1 = 15;
        int num2 = 42;
        int num3 = 7;
        int num4 = 89;
        int max = Math.max(Math.max(num1, num2), Math.max(num3, num4));
        System.out.println("Максимальное число: " + max);
    }
}