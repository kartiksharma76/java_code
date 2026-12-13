package javastreamandlambda;


import java.util.*;
import java.util.function.*;

public class MethodReferenceExamples {

    public static void showExamples() {

        // 1. Static method reference
        Consumer<String> c = System.out::println;
        c.accept("Hello Java");

        // 2. Instance method reference
        String message = "java programming";

        Supplier<String> s = message::toUpperCase;
        System.out.println(s.get());

        // 3. Constructor reference
        Supplier<ArrayList<String>> list =
                ArrayList::new;

        System.out.println(list.get());

        // 4. Arbitrary object method reference
        List<String> names =
                Arrays.asList("Kartik", "Rahul", "Amit");

        names.stream()
                .map(String::toUpperCase)
                .forEach(System.out::println);
    }
}
