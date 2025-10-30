import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.text.ParseException;

import static org.junit.jupiter.api.Assertions.*;

class StackTest {
    Patient patient1, patient2, patient3, patient4, patient5;
    Stack<Patient> stack;

    @BeforeEach
    void setUp() throws ParseException {
        patient1 = new Patient(new PatientIdentity(new Name("Steve", "Leclerc"), new DateOfBirth("23-12-2000")));
        patient2 = new Patient(new PatientIdentity(new Name("Joshua", "Dupain"), new DateOfBirth("19-8-1999")));
        patient3 = new Patient(new PatientIdentity(new Name("Gavin", "Konor"), new DateOfBirth("13-11-1997")));
        patient4 = new Patient(new PatientIdentity(new Name("Mary", "Prescott"), new DateOfBirth("2-8-2006")));
        patient5 = new Patient(new PatientIdentity(new Name("Zack", "Prescott"), new DateOfBirth("23-5-2008")));
        stack = new Stack<Patient>(10);
    }

    @AfterEach
    void tearDown() {
        patient1 = null;
        patient2 = null;
        patient3 = null;
        patient4 = null;
        patient5 = null;
        stack = null;
    }

    /*@Test
    void push() {
    }*/

    @Test
    void pop() {
        stack.push(patient1);
        stack.push(patient2);
        stack.push(patient3);
        Patient result = stack.pop();
        assertEquals(patient3, result);
    }

    @Test
    void empty() {
        stack.push(patient1);
        stack.push(patient2);
        stack.push(patient3);
        stack.empty();
        Patient result = stack.pop();
        assertNull(result);
    }
}