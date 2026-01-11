public class Main {
    public static void main(String[] args) {
        int a = 52;
        int b = 76;
        int c = 2025;
        int d = 2026;

        int max = Math.max(Math.max(a, b), Math.max(c, d));
        System.out.println("Максимальное число: " + max);
    }
}
