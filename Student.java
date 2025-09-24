public class Student {
    // instance variables
    String name;
    int age;

    // Constructor (runs automatically when object is created)
    public Student(String n, int a) {
        name = n;
        age = a;
    }

    // method to display data
    public void display() {
        System.out.println("Name: " + name + ", Age: " + age);
    }

    // main method
    public static void main(String[] args) {
        // Create two Student objects using the constructor
        Student s1 = new Student("Rahul", 18);
        Student s2 = new Student("Priya", 19);

        // Display their data
        s1.display();
        s2.display();
    }
}
