//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

            public static void main(String[] args) {
                // Create Manager object
                Manager manager = new Manager("John Smith", 5000.0, 1500.0);

                // Create Programmer object
                Programmer programmer = new Programmer("Alice Johnson", 160, 25.0);

                // Display information for both employees
                manager.displayInfo();
                programmer.displayInfo();

                // You can also store them in Employee array (polymorphism)
                Employee[] employees = {manager, programmer};

                System.out.println("=== ALL EMPLOYEES ===");
                for (Employee emp : employees) {
                    System.out.println(emp.name + " earns: $" + emp.calculateSalary());
                }
            }
        }