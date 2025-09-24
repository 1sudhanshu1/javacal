public class TypeCastingDemo {
    public static void main(String[] args) {
        // Widening Casting (automatic) - smaller to larger type
        int intVal = 50;
        double doubleVal = intVal;   // int automatically cast to double

        System.out.println("Widening Casting:");
        System.out.println("int value: " + intVal);
        System.out.println("double value (after casting): " + doubleVal);

        // Narrowing Casting (manual) - larger to smaller type
        double d = 9.78;
        int i = (int) d;   // double explicitly cast to int

        System.out.println("\nNarrowing Casting:");
        System.out.println("double value: " + d);
        System.out.println("int value (after casting): " + i);

        // Extra Example: char to int and int to char
        char c = 'A';
        int ascii = c;  // char to int (automatic)
        char newChar = (char) (ascii + 1); // int to char (manual)

        System.out.println("\nChar Casting:");
        System.out.println("char value: " + c);
        System.out.println("ASCII value: " + ascii);
        System.out.println("Next char: " + newChar);
    }
}
