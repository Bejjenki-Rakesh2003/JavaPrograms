package programs;

import java.util.Scanner;

public class _9CompositeRange {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.println("Enter Starting Number: ");
            int startNum = sc.nextInt();
            System.out.println("Enter Ending Number: ");
            int endNum = sc.nextInt();
            if (startNum < 0 || endNum < 0) {
                System.err.println("Please enter Positive Numbers");
            }
        } catch (Exception e) {
            System.err.println("Something went Wrong");
        }
    }
}
