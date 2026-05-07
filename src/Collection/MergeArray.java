package Collection;


import java.util.*;

public class MergeArray{
    public static void main(String[] args) {

        
        List<String> list1 = Arrays.asList("Riya", "Siddhi", "Anmol");

        
        List<String> list2 = Arrays.asList("Prachi", "Riya", "Annu", "Siddhi");

        
        List<String> list3 = new ArrayList<>();

        // Add elements from list1
        for (String s : list1) {
            if (!list3.contains(s)) {
                list3.add(s);
            }
        }

        // Add elements from list2
        for (String s : list2) {
            if (!list3.contains(s)) {
                list3.add(s);
            }
        }

        
        System.out.println("Merged List: " + list3);
    }
}
