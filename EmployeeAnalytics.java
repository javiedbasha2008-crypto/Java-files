import java.util.*;
import java.util.stream.Collectors;

class Employee {
    private String name;
    private String department;
    private double salary;

    public Employee(String name, String department, double salary) {
        this.name = name;
        this.department = department;
        this.salary = salary;
    }

    public String getName() { return name; }
    public String getDepartment() { return department; }
    public double getSalary() { return salary; }

    @Override
    public String toString() {
        return name + " (" + department + "): $" + salary;
    }
}

public class EmployeeAnalytics {
    public static void main(String[] args) {
        List<Employee> employees = Arrays.asList(
            new Employee("Alice", "IT", 75000),
            new Employee("Bob", "HR", 50000),
            new Employee("Charlie", "IT", 85000),
            new Employee("Diana", "Finance", 90000),
            new Employee("Ethan", "HR", 60000)
        );

        // 1. Filter: High earners (> $60,000)
        System.out.println("--- High Earners (> $60,000) ---");
        employees.stream()
                 .filter(e -> e.getSalary() > 60000)
                 .forEach(System.out::println);

        // 2. Group: Group employees by Department
        System.out.println("\n--- Grouped by Department ---");
        Map<String, List<Employee>> byDept = employees.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment));
        byDept.forEach((dept, list) -> System.out.println(dept + ": " + list));

        // 3. Summarize: Average Salary per Department
        System.out.println("\n--- Average Salary by Department ---");
        Map<String, Double> avgSalary = employees.stream()
                .collect(Collectors.groupingBy(
                    Employee::getDepartment,
                    Collectors.averagingDouble(Employee::getSalary)
                ));
        avgSalary.forEach((dept, avg) -> System.out.println(dept + ": $" + avg));
    }
}
