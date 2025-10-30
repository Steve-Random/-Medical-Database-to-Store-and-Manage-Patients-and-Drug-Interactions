import java.text.ParseException;
import java.util.Scanner;

public class PatientIdentity {

    private Name name;
    private DateOfBirth date_of_birth;

    public PatientIdentity(Name nm, DateOfBirth dob) {
        name = nm;
        date_of_birth = dob;
    }

    String getFname() {
        return name.getFirst_Name();
    }

    String getLname() {
        return name.getLast_Name();
    }

    String getName() {
        return name.toString();
    }

    String getDate_of_birth() {
        return date_of_birth.toString();
    }

    String getDate_of_birth_for_CVS() {
        return (String) date_of_birth.getDate_of_birth_for_CVS();
    }

    public String getPatientIdentity() {
        return getName() + getDate_of_birth();
    }

    public static boolean match(PatientIdentity Identity1, PatientIdentity Identity2) {
        return Identity1.getPatientIdentity().equals(Identity2.getPatientIdentity());
    }

    public static boolean isLessThan(PatientIdentity Id1, PatientIdentity Id2) {
        int comp = Id1.getName().toString().compareTo(Id2.getName().toString());

        if (comp < 0) {
            return true;
        } else if (comp > 0) {
            return false;
        } else if (comp == 0) {
            comp = Id1.getDate_of_birth().toString().compareTo(Id2.getDate_of_birth().toString());
            if (comp < 0) {
                return true;
            } else if (comp > 0) {
                return false;
            }
        }
        return false; // Since after all name1 is till not less than name2
    }

    public String toString() {
        return getPatientIdentity();
    }

    // to make a patient Identity from a prescription CVS file.
// file has the order Last Name, First Name, DOB, Medicine Name, Date Issued, Dosage, Prescriber
    public static PatientIdentity makePatientIdentity(String line) throws ParseException {
        try {
            Scanner scanner = new Scanner(line);
            String[] token = line.split(",");

            return (new PatientIdentity(new Name(token[1], token[0]), new DateOfBirth(token[2])));
        } catch (IndexOutOfBoundsException e) {
            return null;
        }
    }

}


