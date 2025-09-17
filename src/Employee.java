// Abstract Employee class
abstract class Employee {
    protected String name;

    // Constructor
    public Employee(String name) {
        this.name = name;
    }

    // Abstract methods that must be implemented by subclasses
    public abstract double calculateSalary();
    public abstract void displayInfo();
}
