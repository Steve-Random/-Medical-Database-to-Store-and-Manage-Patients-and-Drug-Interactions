import java.text.ParseException;
import java.util.Date;
import java.util.Scanner;

public class Prescription {
    private MedecineName medecineName;
    private MedicineDateOfIssue dateOfIssue;
    private MedicineDosage dosage;
    private Prescriber prescriber;

    public Prescription ( MedecineName name, MedicineDateOfIssue date, MedicineDosage dosage_amount, Prescriber pres){
        medecineName = name;
        dateOfIssue = date;
        dosage = dosage_amount;
        prescriber = pres;
    }

    public String getMedecineName() {
        return medecineName.getMedicineName();
    }

    public String getDateOfIssue() {
        return dateOfIssue.getIssuedDate().toString();
    }

    public int getDosage() {
        return dosage.getMedecineDosage();
    }

    public String getPrescriber() {
        return prescriber.getPrescriberName();
    }

    public String getPrescription() {
        return getDateOfIssue() + "" + getMedecineName();
    }

    // file has the order Last Name, First Name, DOB, Medicine Name, Date Issued, Dosage, Prescriber
    public static Prescription makePrescription ( String line ) throws ParseException {
        try {
            Scanner scanner = new Scanner(line);
            String[] token = line.split(",");
            return (new Prescription(new MedecineName( token[3] ), new MedicineDateOfIssue( token[4] ), new MedicineDosage( Integer.parseInt( token[5] )), new Prescriber(token[6])) );
        } catch (IndexOutOfBoundsException e) {
            return null;
        }
    }
}

