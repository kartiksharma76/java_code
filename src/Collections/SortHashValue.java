package Collections;

import java.util.HashMap;
import java.util.Map;

public class SortHashValue {
    public static void main(String[] args) {
        Map<String, Integer> marks = new HashMap<>();

        marks.put("Kartik", 90);
        marks.put("Rahul", 75);
        marks.put("Aman", 85);

        marks.entrySet().stream().sorted(Map.Entry.comparingByValue()).forEach(System.out::println);
    }
}