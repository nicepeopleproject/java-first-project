public class Main {
    public static void main(String[] args) {
        int a = 10;
        int b = 25;
        int c = 15;
        int d = 30;

        int max = a;
        if (b > max) {
            max = b;
        }
        if (c > max) {
            max = c;
        }
        if (d > max) {
            max = d;
        }

        System.out.println("Максимальное число: " + max);
    }
}
