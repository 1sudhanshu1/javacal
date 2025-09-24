public class AreaCalculator {

    // Overloaded method to calculate area of a circle
    double area(double radius) {
        return Math.PI * radius * radius;
    }

    // Overloaded method to calculate area of a rectangle
    int area(int length, int breadth) {
        return length * breadth;
    }

    // Overloaded method to calculate area of a square
    int area(int side) {
        return side * side;
    }

    public static void main(String[] args) {
        AreaCalculator calc = new AreaCalculator();

        // Using overloaded methods
        System.out.println("Area of circle (r=5): " + calc.area(5.0));
        System.out.println("Area of rectangle (4x6): " + calc.area(4, 6));
        System.out.println("Area of square (side=7): " + calc.area(7));
    }
}
