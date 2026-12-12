import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

class PatientRecord<T1, T2> {
    private T1 patientID;
    private T2 doctorAssigned;

    public void addRecord(T1 patientID, T2 doctorAssigned) {
        this.patientID = patientID;
        this.doctorAssigned = doctorAssigned;
    }

    public void displayRecord() {
        System.out.println("Patient ID: " + patientID + " | Doctor Assigned: " + doctorAssigned);
    }
}

public class HospitalPatientSystem {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        // 1. Alphanumeric Patient ID and Doctor Name
        PatientRecord<String, String> record1 = new PatientRecord<>();
        System.out.print("Enter Alphanumeric Patient ID (e.g., P101A): ");
        String alphaId = br.readLine();
        System.out.print("Enter Doctor Assigned: ");
        String doctor1 = br.readLine();
        record1.addRecord(alphaId, doctor1);

        // 2. Numeric Patient ID entered as a String and Doctor Name
        PatientRecord<String, String> record2 = new PatientRecord<>();
        System.out.print("\nEnter Numeric Patient ID (e.g., 2045): ");
        String numericId = br.readLine();
        System.out.print("Enter Doctor Assigned: ");
        String doctor2 = br.readLine();
        record2.addRecord(numericId, doctor2);

        // Display all stored patient records
        System.out.println("\n--- Hospital Patient Records ---");
        record1.displayRecord();
        record2.displayRecord();
        System.out.println("Bharath U\n1WN52CS051");
    }
}
