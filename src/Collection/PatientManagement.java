package Collection;

import java.util.ArrayList;

public class PatientManagement {

    public static void main(String[] args) {

        ArrayList<String> patients = new ArrayList<>();

        
        patients.add("Riya");
        patients.add("Siddhi");
        patients.add("Roshni");

        
        System.out.println("Patient List: " + patients);

        //Search patient
        String searchName = "Riya";
        if (patients.contains(searchName)) {
            System.out.println(searchName + " found in the list");
        } 
        else 
        {
            System.out.println(searchName + " not found");
        }

        
        patients.add("Prachi");

        System.out.println("Updated List: " + patients);
    }
}
