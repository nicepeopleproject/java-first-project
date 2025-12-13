public class Main {
    public static void main(String[] args) {

        int a = 5;
        int b = 12;
        int c = -3;
        int d = 9;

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

