import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.text.ParseException;
import java.util.Date;

import static org.junit.jupiter.api.Assertions.*;

class PatientListTest {
    PatientList patientList1 = new PatientList();
    Patient patient1, patient2, patient3, patient4, patient5;


    @BeforeEach
    void setUp() throws ParseException {
        patient1 = new Patient(new PatientIdentity(new Name("Steve", "Leclerc"), new DateOfBirth("23-12-2000")));
        patient2 = new Patient(new PatientIdentity(new Name("Joshua", "Dupain"), new DateOfBirth("19-8-1999")));
        patient3 = new Patient(new PatientIdentity(new Name("Gavin", "Konor"), new DateOfBirth("13-11-1997")));
        patient4 = new Patient(new PatientIdentity(new Name("Mary", "Prescott"), new DateOfBirth("2-8-2006")));
        patient5 = new Patient(new PatientIdentity(new Name("Zack", "Prescott"), new DateOfBirth("23-5-2008")));
    }

    @AfterEach
    void tearDown() {
        patient1 = null;
        patient2 = null;
        patient3 = null;
        patient4 = null;
        patient5 = null;
        patientList1 = null;
    }

    @Test
    void add() {
        boolean result = patientList1.add(patient1);
        assertEquals(true, result, "result should be true");
    }

    @Test
    void findPatient() throws ParseException {
        for (int i = 0; i < 999; i++) {
            patientList1.add(new Patient(new PatientIdentity(new Name("patient" + i, "patient" + i + 1), new DateOfBirth("22-08-2003"))));
        }
        patientList1.add(patient1);
        Patient result = patientList1.findPatient(patient1.getPatientIdentity());
        assertEquals(patient1, result, "Identity: Leclerc SteveSat Dec 23 00:00:00 EST 2000 was expected");
    }

    @Test
    void findPatientWithLinearSearch() throws ParseException {
        for (int i = 0; i < 999; i++) {
            patientList1.add(new Patient(new PatientIdentity(new Name("patient" + i, "patient" + i + 1), new DateOfBirth("22-08-2003"))));
        }
        patientList1.add(patient1);
        Patient result = patientList1.findPatient((patient1.getPatientIdentity()));
        assertEquals(patient1, result, "Identity: Leclerc SteveSat Dec 23 00:00:00 EST 2000 was expected");
    }

    @Test
    void importFromFile() {
        boolean result = PatientList.importFromFile("patients1000.csv", patientList1);
        assertEquals(true, result, "result should be true");
    }

    @Test
    void saveToFile() {
        boolean result = patientList1.saveToFile("TryPatientFile.xlsx", patientList1);
        assertEquals(true, result, "result should be true");
    }
}
