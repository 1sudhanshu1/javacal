// Class definition
public class Circle {
    double radius = 10;   // default radius

    // Method to calculate area
    public double calculateArea() {
        return Math.PI * radius * radius;
    }

    // Main method
    public static void main(String[] args) {
        Circle c1 = new Circle();  // create object

        System.out.println("Radius of Circle: " + c1.radius);
        System.out.println("Area of Circle: " + c1.calculateArea());
    }
}

