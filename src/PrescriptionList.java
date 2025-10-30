import java.io.File;
import java.io.IOException;
import java.text.ParseException;
import java.util.Scanner;

public class PrescriptionList {

    private ListRecord head;

    public PrescriptionList() {
        head = null;
    }

    private class ListRecord {
        public Prescription prescription;
        public ListRecord next;

        public ListRecord(Prescription pr) {
            prescription = pr;
            next = null;
        }

    }

    // returns true if pr1 comes before pr2
    public static boolean comesBefore(Prescription pr1, Prescription pr2) {
        if (pr1.getDateOfIssue().compareTo(pr2.getDateOfIssue()) < 0) {
            return true;
        } else {
            return false;
        }
    }

    public void add(Prescription pr) {

        ListRecord currentRecord = null;
        ListRecord pBefore = null;
        ListRecord newRecord = new ListRecord(pr);

        if (head == null) {
            head = newRecord;
        } else if (comesBefore(head.prescription, newRecord.prescription)) {
            currentRecord = head;
            head = newRecord;
            newRecord.next = currentRecord;
        }
        else {
            pBefore = head;
            currentRecord = pBefore;
            while (comesBefore(pBefore.prescription, newRecord.prescription)) {
                currentRecord = pBefore;
                pBefore = pBefore.next;
            }
            newRecord.next = pBefore;
            currentRecord.next = newRecord;
        }
    }

    private ListRecord pointOfIteration = null;

    private void initialiseIterator() {
        pointOfIteration = head;
    }

    private Prescription next() {
        if (pointOfIteration.prescription != null) {
            ListRecord hold = pointOfIteration;
            pointOfIteration = pointOfIteration.next;
            return hold.prescription;
        } else {
            return null;
        }
    }

    public static boolean importFromFile(String filename, PatientList plist, PrescriptionList presList) {
        boolean result = true;
        File file = new File(filename);
        Scanner scanner = null;
        try {
            scanner = new Scanner(file);
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                Patient patientInList = plist.findPatient(PatientIdentity.makePatientIdentity(line));
                patientInList.getPatient_prescription_list().add(Prescription.makePrescription(line));
            }
        } catch (IOException e) {
            e.printStackTrace();
            result = false;
        } catch (ParseException e) {
            throw new RuntimeException(e);
        }
        return result;
    }
}

