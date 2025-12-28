public class Main {
    public static void main(String[] args) {
        // Четыре целых числа
        int num1 = 42;
        int num2 = 17;
        int num3 = 89;
        int num4 = 31;
        
        // Находим максимум
        int max = num1;
        
        if (num2 > max) {
            max = num2;
        }
        if (num3 > max) {
            max = num3;
        }
        if (num4 > max) {
            max = num4;
        }
        
        // Выводим результат
        System.out.println("Первое число: " + num1);
        System.out.println("Второе число: " + num2);
        System.out.println("Третье число: " + num3);
        System.out.println("Четвертое число: " + num4);
        System.out.println("=========================");
        System.out.println("Максимальное число: " + max);
    }
}
