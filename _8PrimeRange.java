package programs;

import java.util.Scanner;

public class _8PrimeRange {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.println("Enter Starting Number: ");
            int startNum = sc.nextInt();
            System.out.println("Enter Ending Number: ");
            int endNum = sc.nextInt();
            if (startNum < 1 || endNum < 1) {
                System.err.println("Please enter Positive Numbers");
                System.exit(0);
            }
            else if(startNum>endNum || startNum==endNum) {
                System.err.println("Don't Starting number Should not Greater than or Equal to Ending number");
                System.exit(0);
            }
            //main code
            System.out.println("Prime Numbers between "+startNum+" to "+endNum+" are :");
            for(int i=startNum;i<=endNum;i++) {
                if(_6PrimeOrNot.isPrime(i)) System.out.print(i+"  ");
            }
            System.out.println();
        } catch (Exception e) {
            System.err.println("Something went Wrong");
        }
    }
}
