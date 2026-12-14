package generic;

public class ArrayDisplay {
    public static <T> void printArray(T[] arr){
        for(T x : arr){
            System.out.print(x + " ");
        }
    }

    public static void main(String[] args) {
        Integer [] a = {10,20,30};
        String[] b = {"java","python","c++"};

        printArray(a);
        printArray(b);
    }
}
