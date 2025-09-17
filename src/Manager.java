// Manager class extending Employee
class Manager extends Employee {
    private double baseSalary;
    private double bonus;

    // Constructor
    public Manager(String name, double baseSalary, double bonus) {
        super(name); // Call parent constructor
        this.baseSalary = baseSalary;
        this.bonus = bonus;
    }

    // Implement abstract method - calculate total salary
    @Override
    public double calculateSalary() {
        return baseSalary + bonus;
    }

    // Implement abstract method - display manager info
    @Override
    public void displayInfo() {
        System.out.println("=== MANAGER INFORMATION ===");
        System.out.println("Name: " + name);
        System.out.println("Base Salary: $" + baseSalary);
        System.out.println("Bonus: $" + bonus);
        System.out.println("Total Salary: $" + calculateSalary());
        System.out.println();
    }
}