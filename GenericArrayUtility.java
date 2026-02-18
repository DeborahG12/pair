package Generics;

import java.util.Arrays;

public class GenericArrayUtility {

    public static <T> T[] mergeArrays(T[] a, T[] b) {
        // Create a new array of type T[] with size = a.length + b.length
        // We use Arrays.copyOf to create a new array of the same type as 'a'
        T[] result = Arrays.copyOf(a, a.length + b.length);

        // Copy elements from b into the new array starting after 'a'
        System.arraycopy(b, 0, result, a.length, b.length);

        return result;
    }
}
