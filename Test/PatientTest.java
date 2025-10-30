import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.text.ParseException;

import static org.junit.jupiter.api.Assertions.*;

class PatientTest {
  Patient patient1, patient2;
    @BeforeEach
    void setUp() throws ParseException {
        patient1 = new Patient(new PatientIdentity(new Name("Steve", "Leclerc"), new DateOfBirth("23-12-2000")));
    }

    @AfterEach
    void tearDown() throws ParseException {
         patient1 = null;
    }

    @Test
    void getPatientIdentity() {
        String result = patient1.getPatientIdentity().toString();
        assertEquals(  "Leclerc SteveSat Dec 23 00:00:00 EST 2000", result, "Patient Identity should be: Leclerc SteveSat Dec 23 00:00:00 EST 2000");
    }

    @Test
    void toCVS() {
        String result = patient1.toCVS();
        assertEquals(  "Steve, Leclerc, 23-12-2000, " , result, "Patient in CVS file should be: Steve, Leclerc, 23-12-2000, ");
    }

    @Test
    void makePatient() throws ParseException {
        Patient result1 = Patient.makePatient ("Raboy,Xavier,11-09-2007");
        Patient result2 = Patient.makePatient ("Xavier,11-09-2007");
        assertTrue( PatientIdentity.match(new Patient(new PatientIdentity(new Name("Xavier", "Raboy"), new DateOfBirth("11-09-2007"))).getPatientIdentity(), result1.getPatientIdentity()), "Should return a valid patient.");
        assertEquals(  null , result2, "Should return a valid null.");
    }
}