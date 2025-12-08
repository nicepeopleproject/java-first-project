public class Main {
    public static void main(String[] args) {
        int a = 10;
        int b = 25;
        int c = 15;
        int d = 30;

        int max = Math.max(Math.max(a, b), Math.max(c, d));
        System.out.println("Максимальное число: " + max);
    }
}
