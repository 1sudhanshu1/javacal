import java.util.Scanner;  // import Scanner class

public class SumOfDigitsScanner {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);  // create Scanner object

        // Step 1: take input from user
        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        int sum = 0;

        // Step 2: for loop to extract and add digits
        for (int n = num; n > 0; n = n / 10) {
            int digit = n % 10;   // last digit
            sum = sum + digit;    // add digit to sum
        }

        // Step 3: print result
        System.out.println("Sum of digits of " + num + " = " + sum);

        sc.close(); // close scanner
    }
}
