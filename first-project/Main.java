public class Main {
    public static void main(String[] args) {
        int num1 = 15;
        int num2 = 8;
        int num3 = 23;
        int num4 = 17;

        int max = num1;
        if (num2 > max) max = num2;
        if (num3 > max) max = num3;
        if (num4 > max) max = num4;

        System.out.println("Максимум из четырех чисел: " + max);
    }
}