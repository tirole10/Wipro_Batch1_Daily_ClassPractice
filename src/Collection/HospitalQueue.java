package Collection;

import java.util.LinkedList;

public class HospitalQueue {

    public static void main(String[] args) {

        LinkedList<String> patients = new LinkedList<>();

        
        patients.add("Riya");
        patients.add("Prachi");
        patients.add("Anmol");

        System.out.println("Queue: " + patients);

        
        patients.addFirst("Emergency - Ankit");

        System.out.println("After Emergency: " + patients);

        // Remove patient (first served)
        patients.removeFirst();

        System.out.println("After Treatment: " + patients);

        
        System.out.println("First Patient: " + patients.getFirst());

      
        System.out.println("Last Patient: " + patients.getLast());

        
        System.out.println("All Patients: " + patients);
    }
}
