package generic;

import java.util.ArrayList;
import java.util.List;

public class GenericList {
    public static void main(String[] args) {
        List<Integer>list = new ArrayList<>();

        list.add(10);
        list.add(20);
        list.add(30);
        for (Integer x : list){
            System.out.println(x);
        }
    }
}
