package javastreamandlambda;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class StreamExamples {
    static List<Employee> employees = EmployeeService.getEmployee();

    //1.for each

    public static void printAll() {
        employees.stream().forEach(System.out::println);
    }

    //2.filter
    public static void filterEmployee() {
        employees.stream().filter(e -> e.getSalary() > 60000).forEach(System.out::println);
    }

    //3. map
    public static void getName() {
        employees.stream().map(Employee::getName).forEach(System.out::println);
    }

    //4. sorted
    public static void sortBySalary() {
        employees.stream().sorted(Comparator.comparingDouble(Employee::getSalary)).forEach(System.out::println);
    }

    // 5. sorted descending
    public static void highestSalaryFirst() {
        employees.stream().sorted(Comparator.comparingDouble(Employee::getSalary).reversed()).forEach(System.out::println);
    }

    // 6. limit()
    public static void topThree() {
        employees.stream().sorted(Comparator.comparingDouble(Employee::getSalary).reversed()).limit(3).forEach(System.out::println);
    }

    // 7. skip()
    public static void skipEmployees() {
        employees.stream().skip(3).forEach(System.out::println);
    }

    // 8. distinct()
    public static void uniqueDepartments() {
        employees.stream().map(Employee::getDepartment).distinct().forEach(System.out::println);
    }

    // 9. count()
    public static void countEmployees() {
        long count = employees.stream().filter(e -> e.getSalary() > 50000).count();

        System.out.println(count);
    }

    // 10. min()
    public static void minimumSalary() {
        employees.stream().min(Comparator.comparingDouble(Employee::getSalary)).ifPresent(System.out::println);
    }

    // 11. max()
    public static void maximumSalary() {
        employees.stream().max(Comparator.comparingDouble(Employee::getSalary)).ifPresent(System.out::println);
    }

    // 12. reduce()
    public static void totalSalary() {
        double total = employees.stream().map(Employee::getSalary).reduce(0.0, Double::sum);

        System.out.println(total);
    }

    // 13. collect()
    public static void collectNames() {
        List<String> names = employees.stream().map(Employee::getName).collect(Collectors.toList());

        System.out.println(names);
    }

    // 14. groupingBy()
    public static void groupByDepartment() {
        Map<String, List<Employee>> result = employees.stream().collect(Collectors.groupingBy(Employee::getDepartment));

        System.out.println(result);
    }

    // 15. partitioningBy()
    public static void partitionEmployees() {
        Map<Boolean, List<Employee>> result = employees.stream().collect(Collectors.partitioningBy(e -> e.getSalary() > 60000));

        System.out.println(result);
    }

    // 16. anyMatch()
    public static void checkSalary() {
        boolean result = employees.stream().anyMatch(e -> e.getSalary() > 80000);

        System.out.println(result);
    }

    // 17. allMatch()
    public static void checkAllEmployees() {
        boolean result = employees.stream().allMatch(e -> e.getAge() >= 18);

        System.out.println(result);
    }

    // 18. noneMatch()
    public static void checkNoneMatch() {
        boolean result = employees.stream().noneMatch(e -> e.getSalary() < 0);

        System.out.println(result);
    }

    // 19. findFirst()
    public static void firstEmployee() {
        employees.stream().filter(e -> e.getDepartment().equals("IT")).findFirst().ifPresent(System.out::println);
    }

    // 20. findAny()
    public static void anyEmployee() {
        employees.stream().filter(e -> e.getSalary() > 60000).findAny().ifPresent(System.out::println);
    }

    // 21. flatMap()
    public static void flatMapExample() {
        List<List<Integer>> numbers = Arrays.asList(Arrays.asList(1, 2, 3), Arrays.asList(4, 5, 6), Arrays.asList(7, 8, 9));

        numbers.stream().flatMap(List::stream).forEach(System.out::println);
    }

    // 22. mapToInt()
    public static void averageAge() {
        double average = employees.stream().mapToInt(Employee::getAge).average().orElse(0);

        System.out.println(average);
    }

    // 23. parallelStream()
    public static void parallelExample() {
        employees.parallelStream().forEach(System.out::println);
    }

    // 24. toMap()
    public static void convertToMap() {
        Map<Integer, String> map = employees.stream().collect(Collectors.toMap(Employee::getId, Employee::getName));

        System.out.println(map);
    }

    // 25. Department-wise average salary
    public static void departmentAverage() {
        Map<String, Double> result = employees.stream().collect(Collectors.groupingBy(Employee::getDepartment, Collectors.averagingDouble(Employee::getSalary)));

        System.out.println(result);
    }
}
