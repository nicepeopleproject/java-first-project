public class Main {
    public static void main(String[] args) {
        int a = 913;
        int b = 67;
        int c = 53;
        int d = 21;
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
        System.out.println("Максимум: " + max);
    }
}