package Collection;

import java.util.*;


class Patient implements Comparable<Patient> {
 int id;
 String name;
 int age;

 // Constructor
 Patient(int id, String name, int age) {
     this.id = id;
     this.name = name;
     this.age = age;
 }

 // compareTo method (sorting + duplicate check)
 public int compareTo(Patient p) {
     return this.id - p.id;   // sort by ID
 }

 // toString method (for printing)
 public String toString() {
     return "ID: " + id + ", Name: " + name + ", Age: " + age;
 }
}
public class Hospital {
 public static void main(String[] args) {

     TreeSet<Patient> set = new TreeSet<>();

     // Adding patients
     set.add(new Patient(2, "Rahul", 25));
     set.add(new Patient(1, "Priya", 22));
     set.add(new Patient(3, "Amit", 30));
     set.add(new Patient(1, "Neha", 28)); // duplicate ID

     System.out.println("Unique Patients (Sorted by ID):");

     // Print patients
     for (Patient p : set) {
         System.out.println(p);
     }
 }
}
