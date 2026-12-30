package javastreamandlambda;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.BiFunction;
import java.util.function.Consumer;

public class LambdaExamples {
    //1. No parameter

    public static void noParameter(){
        Runnable r = () ->
                System.out.println("Hello Java");
        r.run();
    }
    //2.Single Parameter

    public static void singleParameter(){
        Consumer<String> c = name-> System.out.println(name);
        c.accept("Kartik");
    }

    //3.Multiple parameter
    public static void multilpleParameters(){
        BiFunction<Integer,Integer,Integer> add = (a,b)->a+b;
        System.out.println(add.apply(10,20));
    }

    //4. Multiple Statement
    public static void multipleStatements(){
        BiFunction<Integer,Integer,Integer> operation = (a,b) -> {
            int result = a * b;
            return  result;
        };
        System.out.println(operation.apply(5,4));
    }

    //4. With Sorting
    public static void sortingLambda(){
        List<Integer>numbers = new ArrayList<>(Arrays.asList(50,10,40,20));
        numbers.sort((a,b) -> a-b);
        System.out.println(numbers);
    }
}
