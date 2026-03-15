
import java.util.Scanner;

public class Problem2 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int[] height = new int[11];
        System.out.println("Enter height of 11 students:");
        for(int i = 0;i < 11;i++){
            height[i] = in.nextInt();
        }
        int total = 0;
        double mean;
        for(int i = 0;i < 11;i++){
            total += height[i];
        }
        mean = total / 11;
        System.out.println("Mean height = " + mean);
    }
}
