import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.text.ParseException;


import static org.junit.jupiter.api.Assertions.*;

class PrescriptionListTest {
    Prescription prescription1, prescription2;
    PrescriptionList prescriptionList;
    PatientList patientList;

    @BeforeEach
    void setUp() throws ParseException {
        prescription1 = new Prescription( new MedecineName( "Sucrodinol"), new MedicineDateOfIssue( "1997-07-30"), new MedicineDosage(10), new Prescriber( "Pitfall"));
        prescription2 = new Prescription( new MedecineName( "Bucrodine"), new MedicineDateOfIssue( "1997-07-25"), new MedicineDosage(30), new Prescriber( "Pitfall"));
        prescriptionList = new PrescriptionList();
        patientList = new PatientList();

    }

    @AfterEach
    void tearDown() {
        prescriptionList = null;
    }

    @Test
    void comesBefore() {
        boolean result = PrescriptionList.comesBefore( prescription1, prescription2);
        assertEquals(false, result);
    }

    @Test
    void importFromFile() {
        boolean fillingPatientList = PatientList.importFromFile("patients1000.csv", patientList);
        boolean result = PrescriptionList.importFromFile("prescriptions1000.csv", patientList, prescriptionList );
        assertEquals( true, result );
    }
}