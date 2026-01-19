// Simple Student class with name and age
public class Student {
    private String name; // student's name
    private int age;     // student's age

    // Constructor: create a new Student with name and age
    public Student(String name, int age) {
        this.name = name;
        this.age = age;
    }

    // Get the student's name
    public String getName() {
        return name;
    }

    // Get the student's age
    public int getAge() {
        return age;
    }

    // Simple string representation for printing
    @Override
    public String toString() {
        return "Student{name='" + name + "', age=" + age + "}";
    }
}
