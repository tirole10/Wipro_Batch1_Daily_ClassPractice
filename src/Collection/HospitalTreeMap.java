package Collection;

import java.util.*;

//Patient class
class Patient {
 int id;
 String name;
 int age;

 // Constructor
 Patient(int id, String name, int age) {
     this.id = id;
     this.name = name;
     this.age = age;
 }

 // For printing
 public String toString() {
     return "ID: " + id + ", Name: " + name + ", Age: " + age;
 }
}


public class HospitalTreeMap {
 public static void main(String[] args) {

     // Create TreeMap
     TreeMap<Integer, Patient> map = new TreeMap<>();

     // Add patients (random order)
     map.put(3, new Patient(3, "Anmol", 30));
     map.put(1, new Patient(1, "Roshni", 25));
     map.put(2, new Patient(2, "Prachi", 22));

     // Update patient
     map.put(2, new Patient(2, "Prachi Updated", 23));

     // Retrieve
     System.out.println("Patient ID 1: " + map.get(1));

     // Check existence
     System.out.println("ID 2 exists: " + map.containsKey(2));

     // Remove
     map.remove(3);

     // Display all (sorted automatically)
     System.out.println("All Patients (Sorted): " + map.values());

     // Count
     System.out.println("Total Patients: " + map.size());

     // Clear
     map.clear();
     System.out.println("After clear: " + map);
 }
}
