package Collections;

import java.util.HashSet;
import java.util.Set;

public class FindDuplicate {
    public static void main(String[] args) {
        int[]arr = {1,2,3,2,4,1};

        Set<Integer>  seen = new HashSet<>();

        for (int n : arr){
            if(!seen.add(n)){
                System.out.println("Duplicate: " + n);
            }
        }
    }
}
