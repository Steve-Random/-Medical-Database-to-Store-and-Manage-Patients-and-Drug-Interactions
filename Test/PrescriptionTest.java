import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.text.ParseException;
import java.util.Date;

import static org.junit.jupiter.api.Assertions.*;

class PrescriptionTest {
    Prescription prescription1, prescription2;
    @BeforeEach
    void setUp() throws ParseException {
        prescription1 = new Prescription( new MedecineName( "Sucrodinol"), new MedicineDateOfIssue( "1997-07-30"), new MedicineDosage(10), new Prescriber( "Pitfall"));
        prescription2 = new Prescription( new MedecineName( "Bucrodine"), new MedicineDateOfIssue( "1997-07-25"), new MedicineDosage(30), new Prescriber( "Pitfall"));
    }

    @AfterEach
    void tearDown() {
        prescription1 = null;
        prescription2 = null;
    }

    @Test
    void getMedecineName() {
        String result = prescription1.getMedecineName();
        assertEquals("Sucrodinol", result );
    }

    @Test
    void getDateOfIssue() throws ParseException {
        String result = prescription1.getDateOfIssue().toString();
        assertEquals((new MedicineDateOfIssue("1997-07-30").toString()), result);
    }

    @Test
    void getDosage() {
        int result = prescription1.getDosage();
        assertEquals( 10, result);
    }

    @Test
    void getPrescriber() {
        String result = prescription1.getPrescriber();
        assertEquals( "Pitfall", result);

    }

    @Test
    void getPrescription() {
        String result = prescription1.getPrescription();
        assertEquals( "Wed Jul 30 00:00:00 EDT 1997Sucrodinol", result);
    }

    @Test
    void makePrescription() throws ParseException {
        String line = "Leclerc,Steve,2000-08-22,Napzinol,2017-09-12,15,Dufen";
        Prescription result = Prescription.makePrescription( line );
        assertEquals( new Prescription( new MedecineName( "Napzinol"), new MedicineDateOfIssue( "2017-09-12"), new MedicineDosage(15), new Prescriber("Dufen")).getPrescription(), result.getPrescription());
    }
}