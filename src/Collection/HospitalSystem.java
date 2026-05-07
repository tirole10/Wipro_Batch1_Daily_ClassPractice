package Collection;

import java.util.HashSet;

class Patient {
    int id;

    Patient(int id) {
        this.id = id;
    }

    // Override hashCode
    public int hashCode() {
        return id;
    }

    // Override equals
    public boolean equals(Object obj) {
        Patient p = (Patient) obj;
        return this.id == p.id;
    }
}

public class HospitalSystem {
    public static void main(String[] args) {

        HashSet<Patient> set = new HashSet<>();

        Patient p1 = new Patient(1);
        Patient p2 = new Patient(2);
        Patient p3 = new Patient(1); 

        set.add(p1);
        set.add(p2);
        set.add(p3);

        System.out.println("Total unique patients: " + set.size());
    }
}
