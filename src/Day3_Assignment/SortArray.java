package Day3_Assignment;

import java.util.*;

public class SortArray {
    public static void main(String[] args) {

        int arr[] = {5, 2, 9, 1, 7};

        // Ascending Order
        Arrays.sort(arr);
        System.out.println("Ascending Order:");
        for(int num : arr) {
            System.out.print(num + " ");
        }

        // Descending Order
        System.out.println("\nDescending Order:");
        for(int i = arr.length - 1; i >= 0; i--) {
            System.out.print(arr[i] + " ");
        }
    }
}