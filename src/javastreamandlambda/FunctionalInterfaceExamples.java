package javastreamandlambda;


import java.util.function.*;

public class FunctionalInterfaceExamples {

    public static void mainExamples() {

        // 1. Predicate
        Predicate<Integer> isEven = n -> n % 2 == 0;

        System.out.println(isEven.test(10));

        // 2. Function
        Function<Integer, Integer> square = n -> n * n;

        System.out.println(square.apply(5));

        // 3. Consumer
        Consumer<String> print = name -> System.out.println(name);

        print.accept("Java Developer");

        // 4. Supplier
        Supplier<String> message = () -> "Welcome to Java Stream API";

        System.out.println(message.get());

        // 5. BiPredicate
        BiPredicate<Integer, Integer> greater = (a, b) -> a > b;

        System.out.println(greater.test(20, 10));

        // 6. BiFunction
        BiFunction<Integer, Integer, Integer> sum = (a, b) -> a + b;

        System.out.println(sum.apply(10, 20));

        // 7. BiConsumer
        BiConsumer<String, Integer> details = (name, age) -> System.out.println(name + " " + age);

        details.accept("Kartik", 23);

        // 8. UnaryOperator
        UnaryOperator<Integer> increment = n -> n + 1;

        System.out.println(increment.apply(10));

        // 9. BinaryOperator
        BinaryOperator<Integer> multiply = (a, b) -> a * b;

        System.out.println(multiply.apply(5, 4));
    }
}
