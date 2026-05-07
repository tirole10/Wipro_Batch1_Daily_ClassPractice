package Day11_Assignment;

import java.util.*;

public class SortMapByKeys {
    public static void main(String[] args) {
        Map<Integer, String> map = new HashMap<>();

        map.put(3, "Apple");
        map.put(1, "Banana");
        map.put(2, "Mango");

        // Sorting using TreeMap
        Map<Integer, String> sortedMap = new TreeMap<>(map);

        System.out.println("Sorted Map by Keys:");
        for (Map.Entry<Integer, String> entry : sortedMap.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }
    }
}
