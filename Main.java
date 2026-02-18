package Generics;

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        // Test with Integer arrays
        Integer[] intArr1 = { 1, 2, 3 };
        Integer[] intArr2 = { 4, 5, 6 };

        System.out.println("Merging Integer Arrays:");
        System.out.println("Array 1: " + Arrays.toString(intArr1));
        System.out.println("Array 2: " + Arrays.toString(intArr2));

        Integer[] mergedInt = GenericArrayUtility.mergeArrays(intArr1, intArr2);
        System.out.println("Merged Integer Array: " + Arrays.toString(mergedInt));

        System.out.println();

        // Test with String arrays
        String[] strArr1 = { "apple", "banana" };
        String[] strArr2 = { "cherry", "date" };

        System.out.println("Merging String Arrays:");
        System.out.println("Array 1: " + Arrays.toString(strArr1));
        System.out.println("Array 2: " + Arrays.toString(strArr2));

        String[] mergedStr = GenericArrayUtility.mergeArrays(strArr1, strArr2);
        System.out.println("Merged String Array: " + Arrays.toString(mergedStr));
    }
}
