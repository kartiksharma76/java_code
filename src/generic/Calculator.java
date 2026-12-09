package generic;

public class Calculator {

    // T must extend Number
    public static <T extends Number> double square(T num) {
        return num.doubleValue() * num.doubleValue();
    }

    public static <T extends Number> double add(T a, T b) {
        return a.doubleValue() + b.doubleValue();
    }

    public static <T extends Comparable<T>> T findMax(T a, T b) {
        return a.compareTo(b) > 0 ? a : b;
    }

    public static <T extends Comparable<T>> T findMin(T a, T b) {
        return a.compareTo(b) < 0 ? a : b;
    }

    public static void main(String[] args) {

        System.out.println(square(5));
        System.out.println(add(10, 20.5));
        System.out.println(findMax(10, 50));
        System.out.println(findMin(10, 50));
    }
}