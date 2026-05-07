package Day11_Assignment;

import java.util.*;

public class MaxFrequency {
    public static void main(String[] args) {
        int[] arr = {1, 3, 2, 3, 4, 3, 2, 1};

        Map<Integer, Integer> map = new HashMap<>();

        // Count frequency
        for (int num : arr) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        int maxElement = arr[0];
        int maxCount = 0;

        // Find max frequency element
        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            if (entry.getValue() > maxCount) {
                maxCount = entry.getValue();
                maxElement = entry.getKey();
            }
        }

        System.out.println("Element with max frequency: " + maxElement);
    }
}
