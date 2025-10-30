
import java.io.FileNotFoundException;
import java.text.ParseException;
import java.io.FileWriter;
import java.io.File;
import java.io.IOException;
import java.util.Scanner;


public class PatientList {

    private Patient[] patientArray = null;
    private final int MAX_PATIENTS = 1000;

    Tree patientTree = null; //which is a binary search tree

    public PatientList() {
        patientTree = new Tree();
        //patientArray = new Patient[MAX_PATIENTS];
    }

    // Adds a patient to the database. Returns true if this succeeds, false otherwise.
    public boolean add(Patient patient) {
        return patientTree.add(patient);
        //return addInOrder( patientArray, patient );
    }

    // Adds a patient to the (array) database in correct order.
    private boolean addInOrder(Patient[] array, Patient patient) {
        int current_index = findGreatestNonNullIndex(array);

        while ((current_index >= 0) && (!PatientIdentity.isLessThan(array[current_index].getPatientIdentity(), patient.getPatientIdentity()))) {
            swapArrayContent(array, current_index, current_index + 1);
            current_index--;
        }
        if (!((current_index + 1) > array.length) && (array[current_index + 1] == null)) {
            array[current_index + 1] = patient;
            return true;
        } else {
            return false;
        }
    }

    // Finding index of greatest patient
    private static int findGreatestNonNullIndex(Patient[] array) {
        for (int i = 0; i <= array.length; i++) {
            if (array[i] == null) {
                return i - 1;
            }
        }
        return array.length;
    }

    //Function to swap contain of patient array
    private static void swapArrayContent(Patient[] array, int index1, int index2) {
        Patient container = array[index1];
        array[index1] = array[index2];
        array[index2] = container;
    }

    // Returns Patient matching the given identity, null if not found.
    public Patient findPatient(PatientIdentity id) {
        return patientTree.find(id);
    }

    //To search up Patients (Binary search for an array)
    private static Patient binarySearch(Patient[] array, PatientIdentity Id) {
        int upper = array.length;
        int lower = 0;

        while (lower <= upper) {
            int middle = (lower + upper) / 2;

            if (PatientIdentity.match(array[middle].getPatientIdentity(), Id)) {
                return array[middle];
            } else if (PatientIdentity.isLessThan(array[middle].getPatientIdentity(), Id)) {
                lower = middle + 1;
            } else {
                upper = middle - 1;
            }
        }
        return null;
    }
    //IteratorForLinearSearch

    private int indexOfIteration = -1;

    private void initialiseIterator() {
        indexOfIteration = 1;
    }

    private Patient next() {
        if (!(patientArray[indexOfIteration] == null)) {
            return patientArray[indexOfIteration++];
        }
        return null;
    }

    // Linear search for array using iterator
    private Patient linearSearch(Patient[] array, PatientIdentity id) {
        Patient result = null;
        initialiseIterator();
        while ((result = next()) != null) {
            if (PatientIdentity.match(array[indexOfIteration].getPatientIdentity(), id)) {
                result = next();
            }
            return result;
        }
        return null;
    }

    // Returns Patient matching the given identity, null if not found (Linear Search version).
    public Patient findPatientWithLinearSearch(PatientIdentity id) {
        return linearSearch(patientArray, id);
    }

    public boolean saveToFile(String filename, PatientList Plist) {
        boolean result = true;
        File file = new File(filename);
        FileWriter writer = null;
        try {
            writer = new FileWriter(file);
            initialiseIterator();
            for (int i = 0; i < patientArray.length; i++) {
                writer.write(Plist.next().toCVS() + "\n");
            }
            writer.close();
        } catch (IOException e) {
            e.printStackTrace();
            result = false;
        } catch (NullPointerException e) {
            result = true;
        }
        return result;
    }

    public static boolean importFromFile(String filename, PatientList Plist) {
        boolean result = true;
        File file = new File(filename);
        Scanner scanner = null;
        try {
            scanner = new Scanner(file);
            while (scanner.hasNextLine()) {
                Plist.add(Patient.makePatient(scanner.nextLine()));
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


