import java.util.Scanner;

public class Problem4 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = in.nextInt();
        int temp = num;
        int count = 0;
        
        while(temp != 0){
            temp /= 10;
            count++;
        }
        int[] digits = new int[count];
        temp = num;

        for(int i = count - 1;i >= 0;i--){
            digits[i] = temp % 10;
            temp /= 10;
        }
        int[] reverse = new int[count];
        for(int i = 0;i < count;i++){
            reverse[i] = digits[count - 1 - i];
        }
        System.out.print("Reversed Number: ");
        for(int i = 0;i < count;i++){
            System.out.print(reverse[i]);
        }
    }
}
