public class MethodExample {

    // A method that adds two numbers and returns the sum
    int addNumbers(int a, int b) {
        int sum = a + b;
        return sum;   // return result
    }

    // A method that prints a greeting message
    void greet(String name) {
        System.out.println("Hello, " + name + "!");
    }

    public static void main(String[] args) {
        // Create object of MethodExample class
        MethodExample obj = new MethodExample();

        // Call addNumbers() method
        int result = obj.addNumbers(10, 20);
        System.out.println("Sum of 10 and 20 is: " + result);

        // Call greet() method
        obj.greet("Sudhanshu");
    }
}
