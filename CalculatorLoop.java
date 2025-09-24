public class CalculatorLoop {
    public static void main(String[] args) {
        // Step 1: Fixed numbers
        int num1 = 20;
        int num2 = 10;

        // Step 2: Operators in an array
        char[] operators = {'+', '-', '*', '/'};

        // Step 3: Loop through each operator
        for (int i = 0; i < operators.length; i++) {
            char op = operators[i];
            int result = 0;

            // Step 4: Perform operation
            if (op == '+') {
                result = num1 + num2;
            } else if (op == '-') {
                result = num1 - num2;
            } else if (op == '*') {
                result = num1 * num2;
            } else if (op == '/') {
                if (num2 != 0) {
                    result = num1 / num2;
                } else {
                    System.out.println("Error: Division by zero!");
                    continue; // skip this loop
                }
            }

            // Step 5: Print result
            System.out.println(num1 + " " + op + " " + num2 + " = " + result);
        }
    }
}
