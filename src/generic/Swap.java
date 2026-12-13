package generic;

public class Swap {
    public static <T> void swap(T[] arr, int i, int j) {
        T temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
    public static void main(String[] args) {
        Integer[] arr = {10, 20, 30};

        swap(arr, 0, 2);

        for (Integer x : arr) {
            System.out.print(x + " ");
        }
    }
}
