// Programmer class extending Employee
class Programmer extends Employee {
    private int workingHours;
    private double hourlyRate;

    // Constructor
    public Programmer(String name, int workingHours, double hourlyRate) {
        super(name);
        this.workingHours = workingHours;
        this.hourlyRate = hourlyRate;
    }

    // Implement abstract method - calculate salary based on hours * rate
    @Override
    public double calculateSalary() {
        return workingHours * hourlyRate;
    }

    // Implement abstract method - display programmer info
    @Override
    public void displayInfo() {
        System.out.println("=== PROGRAMMER INFORMATION ===");
        System.out.println("Name: " + name);
        System.out.println("Working Hours: " + workingHours);
        System.out.println("Hourly Rate: $" + hourlyRate);
        System.out.println("Total Salary: $" + calculateSalary());
        System.out.println();
    }
}