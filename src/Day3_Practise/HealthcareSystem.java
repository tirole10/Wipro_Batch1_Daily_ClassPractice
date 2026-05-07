package Day3_Practise;

// 1. Patient Class (Encapsulation)
class Patient {
    private int id;
    private String name;
    private int age;
    private String illness;

    // Setters 
    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setIllness(String illness) {
        this.illness = illness;
    }

    // Getters
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getIllness() {
        return illness;
    }
}

// 2. Interface
interface PatientService {
    void registerPatient(Patient p);
    void showPatients();
}

// 3. Implementation Class 
class PatientServiceImpl implements PatientService {

    private Patient[] patients = new Patient[10]; //  ARRAY LINE
    private int count = 0;

    
    public void registerPatient(Patient p) {
        patients[count++] = p;
        System.out.println("Patient Registered: " + p.getName());
    }

    
    public void showPatients() {
        System.out.println("\n--- Patient Details ---");
        for (int i = 0; i < count; i++) {
            System.out.println(
                "ID: " + patients[i].getId() +
                ", Name: " + patients[i].getName() +
                ", Age: " + patients[i].getAge() +
                ", Illness: " + patients[i].getIllness()
            );
        }
    }
}

// 4. Abstract Class
abstract class Doctor {
    protected String name;
    protected String specialization;

    public Doctor(String name, String specialization) {
        this.name = name;
        this.specialization = specialization;
    }

    abstract void diagnose(Patient patient);
}

// 5. General Physician
class GeneralPhysician extends Doctor {

    public GeneralPhysician(String name) {
        super(name, "General");
    }

    
    void diagnose(Patient patient) {
        System.out.println("Dr. " + name + " (General Physician) diagnosed "
                + patient.getName() + " with " + patient.getIllness());
    }
}

// 6 Cardiologist
class Cardiologist extends Doctor {

    public Cardiologist(String name) {
        super(name, "Cardiology");
    }

    
    void diagnose(Patient patient) {
        if (patient.getIllness().toLowerCase().contains("heart")) {
            System.out.println("Dr. " + name + " (Cardiologist) treated heart patient: "
                    + patient.getName());
        } else {
            System.out.println("Dr. " + name + " (Cardiologist) referred "
                    + patient.getName() + " to General Physician");
        }
    }
}

// 7. Main Class
public class HealthcareSystem {

    public static void main(String[] args) {

        
        Patient p1 = new Patient();
        p1.setId(1);
        p1.setName("Prachi");
        p1.setAge(28);
        p1.setIllness("Fever");

        Patient p2 = new Patient();
        p2.setId(2);
        p2.setName("Ram");
        p2.setAge(45);
        p2.setIllness("Heart Problem");

        
        PatientService service = new PatientServiceImpl();

        
        service.registerPatient(p1);
        service.registerPatient(p2);

        // Show patients
        service.showPatients();

        // Doctors
        Doctor doc1 = new GeneralPhysician("Patidar");
        Doctor doc2 = new Cardiologist("Patel");

        System.out.println("\n--- Diagnosis ---");

        // Polymorphism
        doc1.diagnose(p1);
        doc1.diagnose(p2);

        doc2.diagnose(p1);
        doc2.diagnose(p2);
    }
}