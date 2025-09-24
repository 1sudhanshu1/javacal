// Car class
class Car {
    // method 1
    public void fullThrottle() {
        System.out.println("The car is going as fast as it can!");
    }

    // method 2
    public void speed(int maxSpeed) {
        System.out.println("Max speed is: " + maxSpeed + " km/h");
    }
}

// Main class
public class Main {
    public static void main(String[] args) {
        // Create a Car object named myCar
        Car myCar = new Car();

        // Call the methods on myCar
        myCar.fullThrottle();
        myCar.speed(200);
    }
}

