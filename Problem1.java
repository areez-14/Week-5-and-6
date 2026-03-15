import java.util.Scanner;

public class Problem1 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int[] age = new int[10];
        System.out.println("Enter age of 10 students:");
        for(int i = 0;i < 10;i++){
            age[i] = in.nextInt();
        }
        for(int i = 0;i < 10;i++){
            if(age[i] >= 18){
                System.out.println("Student " + (i + 1) + " is eligible to vote");
            }
            else{
                System.out.println("Student " + (i + 1) + " is not eligible to vote");
            }
        }
    }
}
