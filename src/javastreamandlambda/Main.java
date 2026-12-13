package javastreamandlambda;

public class Main {
    public static void main(String[] args) {

        System.out.println("===== LAMBDA EXPRESSIONS =====");

        LambdaExamples.noParameter();
        LambdaExamples.singleParameter();
        LambdaExamples.multilpleParameters();
        LambdaExamples.multipleStatements();
        LambdaExamples.sortingLambda();

        System.out.println("\n===== FUNCTIONAL INTERFACES =====");

        FunctionalInterfaceExamples.mainExamples();

        System.out.println("\n===== METHOD REFERENCES =====");

        MethodReferenceExamples.showExamples();

        System.out.println("\n===== STREAM API =====");

        StreamExamples.printAll();

        StreamExamples.filterEmployee();
        StreamExamples.getName();
        StreamExamples.sortBySalary();
        StreamExamples.highestSalaryFirst();
        StreamExamples.topThree();
        StreamExamples.skipEmployees();
        StreamExamples.uniqueDepartments();
        StreamExamples.countEmployees();
        StreamExamples.minimumSalary();
        StreamExamples.maximumSalary();
        StreamExamples.totalSalary();
        StreamExamples.collectNames();
        StreamExamples.groupByDepartment();
        StreamExamples.partitionEmployees();
        StreamExamples.checkSalary();
        StreamExamples.checkAllEmployees();
        StreamExamples.checkNoneMatch();
        StreamExamples.firstEmployee();
        StreamExamples.anyEmployee();
        StreamExamples.flatMapExample();
        StreamExamples.averageAge();
        StreamExamples.parallelExample();
        StreamExamples.convertToMap();
        StreamExamples.departmentAverage();
    }
}
