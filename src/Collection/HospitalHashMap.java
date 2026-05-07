package Collection;

import java.util.*;

class Patients {
    int id;
    String name;
    int age;

    Patients(int id, String name, int age) {
        this.id = id;
        this.name = name;
        this.age = age;
    }

    public String toString() {
        return "ID: " + id + ", Name: " + name + ", Age: " + age;
    }
}

public class HospitalHashMap {
    public static void main(String[] args) {

        HashMap<Integer, Patients> map = new HashMap<>();

        // Add patients
        map.put(1, new Patients(1, "Riya", 25));
        map.put(2, new Patients(2, "Prachi", 22));

        // Update patient
        map.put(2, new Patients(2, "Prachi Updated", 23));

        // Retrieve
        System.out.println("Patient ID 1: " + map.get(1));

        // Check existence
        System.out.println("ID 2 exists " + map.containsKey(2));

        // Remove
        map.remove(1);

        // List all
        System.out.println("All Patients: " + map.values());

        // Count
        System.out.println("Total Patients: " + map.size());

        // Clear
        map.clear();
        System.out.println("After clear: " + map);
    }
}
