// Parent class
class Animal {
    String name;

    public void eat() {
        System.out.println(name + " is eating.");
    }

    public void sleep() {
        System.out.println(name + " is sleeping.");
    }
}

// Child class (inherits from Animal)
class Dog extends Animal {
    public void bark() {
        System.out.println(name + " is barking.");
    }
}

// Main class to test
public class InheritanceExample {
    public static void main(String[] args) {
        // Create a Dog object
        Dog d = new Dog();
        d.name = "Tommy";

        // Call methods from Animal (parent class)
        d.eat();
        d.sleep();

        // Call method from Dog (child class)
        d.bark();
    }
}
