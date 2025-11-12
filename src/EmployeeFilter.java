import java.util.ArrayList;
import java.util.function.Predicate;

public class EmployeeFilter {

    public static void main(String[] args) {
        ArrayList<Employee> employees = new ArrayList<>();
        employees.add(new Employee("Alice", 85000, true));
        employees.add(new Employee("Bob", 45000, false));
        employees.add(new Employee("Carol", 52000, false));
        employees.add(new Employee("David", 95000, true));
        employees.add(new Employee("Eva", 60000, false));
        employees.add(new Employee("Tiwi", 1000000000, true));

        // ✅ Now you call printIf() 3 times here instead of looping manually
        // Example:
        System.out.println("Employees earning more than 70,000: ");
        printIf(employees, employee -> employee.getSalary() > 70000);

        System.out.println("\nEmployees who are managers: ");
         printIf(employees, employee -> employee.isManager());

         System.out.println("\nEmployees not managers but earning more than 50,000: ");
         printIf(employees, employee -> employee.getSalary() > 50000 && !employee.isManager());
    }

    // ✅ This method should just loop and print based on the given condition
    public static void printIf(ArrayList<Employee> employees, Predicate<Employee> condition) {
        for (Employee employee : employees) {
            if (condition.test(employee)) {
                System.out.println(employee);
            }
        }
    }
}
