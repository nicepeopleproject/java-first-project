public class Main {
    public static void main(String[] args) {
        // Объявляем четыре целых числа
        int num1 = 25;
        int num2 = 100;
        int num3 = 78;
        int num4 = 42;


        int max1_2 = Math.max(num1, num2); // Максимум из num1 и num2
        int max3_4 = Math.max(num3, num4); // Максимум из num3 и num4
        int overallMax = Math.max(max1_2, max3_4); // Максимум из двух промежуточных максимумов

        // Выводим результат
        System.out.println("Число 1: " + num1);
        System.out.println("Число 2: " + num2);
        System.out.println("Число 3: " + num3);
        System.out.println("Число 4: " + num4);
        System.out.println("--------------------");
        System.out.println("Максимальное число из четырех: " + overallMax);
    }
}