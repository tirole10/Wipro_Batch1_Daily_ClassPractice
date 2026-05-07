package Day11_Assignment;

import java.util.*;

public class RemoveDuplicates {
    public static void main(String[] args) {
        String str = "programming";

        Set<Character> set = new LinkedHashSet<>();

        for (char ch : str.toCharArray()) {
            set.add(ch);
        }

        StringBuilder result = new StringBuilder();

        for (char ch : set) {
            result.append(ch);
        }

        System.out.println("After removing duplicates: " + result);
    }
}
