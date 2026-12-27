package javastreamandlambda;

import java.util.Arrays;
import java.util.List;

public class EmployeeService {
    public static List<Employee> getEmployee(){
        return Arrays.asList(
                new Employee(1, "Kartik", "IT", 65000, 23),
                new Employee(2, "Rahul", "HR", 45000, 25),
                new Employee(3, "Amit", "IT", 80000, 28),
                new Employee(4, "Priya", "Finance", 55000, 24),
                new Employee(5, "Neha", "HR", 70000, 26),
                new Employee(6, "Rohit", "IT", 90000, 30),
                new Employee(7, "Anjali", "Finance", 60000, 27),
                new Employee(8, "Vikas", "IT", 40000, 22)
        );
    }
}
