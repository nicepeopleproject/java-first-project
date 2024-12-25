public class Main {
    public static void main(String[] args) {
        int a = 5;
        int b = 10;
        int c = 15;
        int d = 20;

        int max = Math.max(Math.max(a, b), Math.max(c, d));
        System.out.println("Максимальное число: " + max);
    }
}
