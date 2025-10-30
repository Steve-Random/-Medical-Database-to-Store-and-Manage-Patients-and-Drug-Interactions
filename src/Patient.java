import java.io.IOException;
import java.text.ParseException;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class Patient {
    private PatientIdentity patient_identity;
    private PrescriptionList patient_prescription_list;

    public Patient(PatientIdentity PI) throws ParseException {
        patient_identity = PI;
        patient_prescription_list = new PrescriptionList();
    }

    public PatientIdentity getPatientIdentity() {
        return patient_identity;
    }
    public  PrescriptionList getPatient_prescription_list(){ return patient_prescription_list;}

    public String toString() {
        return "Identity: " + getPatientIdentity();
    }

//returns data of patient to be written in a csv file.
    public String toCVS() {
        return (patient_identity.getFname() + ", " + patient_identity.getLname() + ", " + patient_identity.getDate_of_birth_for_CVS() + ", ");
    }

    // file has the order Last Name, First Name, DOB. (making a patient from a csv file)
    public static Patient makePatient ( String line ) throws ParseException {
        try {
            Scanner scanner = new Scanner(line);
            String[] token = line.split(",");
            return (new Patient(new PatientIdentity(new Name(token[1], token[0]), new DateOfBirth(token[2]))));
        } catch (IndexOutOfBoundsException e) {
            return null;
        }
    }
}
