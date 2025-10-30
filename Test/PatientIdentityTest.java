import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;

import java.text.ParseException;

import static org.junit.jupiter.api.Assertions.*;

class PatientIdentityTest {
    PatientIdentity Id1, Id2, Id3;
    @BeforeEach
    void setUp() throws ParseException {
         Id1 = new PatientIdentity(new Name("Steve", "Leclerc"), new DateOfBirth("23-12-2000"));
         Id2 = new PatientIdentity(new Name("John", "Dupain"), new DateOfBirth("27-08-2007"));
         Id3 = new PatientIdentity(new Name("Steve", "Leclerc"), new DateOfBirth("23-12-2000"));
    }
    @AfterEach
    void tearDown() throws ParseException {
        Id1 = null;
        Id2 = null;
        Id3 = null;
    }

    @org.junit.jupiter.api.Test
    void getName() throws ParseException {
        String result = Id1.getName();
        assertEquals( "Leclerc Steve", result, "Name should be: Leclerc Steve");
    }

    @org.junit.jupiter.api.Test
    void getFname() throws ParseException {
        String result = Id1.getFname();
        assertEquals( "Steve", result, "First Name should be: Steve");
    }

    @org.junit.jupiter.api.Test
    void getLname() throws ParseException {
        String result = Id1.getLname();
        assertEquals( "Leclerc", result, "Last Name should be: Leclerc");
    }

    @org.junit.jupiter.api.Test
    void getDate_of_birth() throws ParseException {
        String result = Id1.getDate_of_birth();
        assertEquals(  "Sat Dec 23 00:00:00 EST 2000", result, "Date of Birth should be: Sat Dec 23 00:00:00 EST 2000");
    }

    @org.junit.jupiter.api.Test
    void getPatientIdentity() throws ParseException {
        String result = Id1.getPatientIdentity();
        assertEquals(  "Leclerc SteveSat Dec 23 00:00:00 EST 2000", result, "Patient Identity should be: Leclerc SteveSat Dec 23 00:00:00 EST 2000");
    }

    @org.junit.jupiter.api.Test
    void match() throws ParseException {
        boolean result = !( PatientIdentity.match(Id1, Id2) ) && PatientIdentity.match(Id1, Id3);
        assertEquals(  true, result, "match result should be: true");
    }

    @org.junit.jupiter.api.Test
    void isLessThan() throws ParseException {
        boolean result = !( PatientIdentity.isLessThan(Id1, Id2) ) && !( PatientIdentity.isLessThan(Id1, Id3) );
        assertEquals(  true, result, "isLessThan result should be: true");
    }
}