package programs;

import java.util.Scanner;

public class _15PrintNegativePositive{
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.println("Enter a Number: ");
            int number = sc.nextInt();
            if (number < 0) {
                System.out.print("It's a Negative Number Positive for this is:  "+(number*(-1)));
            }else if(number > 0){
                System.out.print("It's a Positive Number Negative for this is:  "+(number*(-1)));
            }else{
                System.out.print("It is Zero +0 and -0 and 0 is same");
            }
        } catch (Exception e) {
            System.err.println("Something went wrong");
            e.printStackTrace();
        }
    }
}
