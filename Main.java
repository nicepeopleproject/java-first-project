import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;
import static java.lang.Integer.parseInt;


public class Main {
    public static void main(String[] args) throws IOException {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Integer> nums = new ArrayList<>();
        for (int i = 0; i<4; i++){
            System.out.println("Введите число номер " + (i+1) + ": ");
            int k = scanner.nextInt();
            nums.add(k);
        }
        System.out.println("Максимальное число: " + MaxVal(nums));
    }

    public static int MaxVal(ArrayList<Integer> list){
        int max = 0;
        for (int i = 0; i < list.size(); i++) {
            max = Math.max(max, list.get(i));
        }
        return max;
    }
}