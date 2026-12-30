package generic;

public class GenericMethods {

    // 1. Print any type
    public static <T> void print(T value) {
        System.out.println(value);
    }

    // 2. Return any type
    public static <T> T getValue(T value) {
        return value;
    }

    // 3. Print array
    public static <T> void printArray(T[] arr) {
        for (T value : arr) {
            System.out.print(value + " ");
        }
        System.out.println();
    }

    // 4. Find first element
    public static <T> T getFirst(T[] arr) {
        return arr[0];
    }

    // 5. Find last element
    public static <T> T getLast(T[] arr) {
        return arr[arr.length - 1];
    }

    // 6. Swap two elements
    public static <T> void swap(T[] arr, int i, int j) {
        T temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    // 7. Count array elements
    public static <T> int count(T[] arr) {
        return arr.length;
    }

    // 8. Search element
    public static <T> boolean search(T[] arr, T key) {
        for (T value : arr) {
            if (value.equals(key)) {
                return true;
            }
        }
        return false;
    }

    // 9. Compare two values
    public static <T> boolean compare(T a, T b) {
        return a.equals(b);
    }

    // 10. Reverse array
    public static <T> void reverse(T[] arr) {
        int left = 0;
        int right = arr.length - 1;

        while (left < right) {
            T temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;

            left++;
            right--;
        }
    }

    public static void main(String[] args) {

        print("Hello Java");
        print(100);

        Integer[] numbers = {10, 20, 30, 40, 50};

        printArray(numbers);

        System.out.println("First: " + getFirst(numbers));
        System.out.println("Last: " + getLast(numbers));

        swap(numbers, 0, 4);
        printArray(numbers);

        System.out.println("Count: " + count(numbers));

        System.out.println("Search: " + search(numbers, 30));

        System.out.println("Compare: " + compare(10, 10));

        reverse(numbers);
        printArray(numbers);
    }
}