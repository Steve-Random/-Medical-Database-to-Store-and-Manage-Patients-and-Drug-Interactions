import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import javax.swing.tree.TreeNode;
import java.text.ParseException;

import static org.junit.jupiter.api.Assertions.*;

class TreeTest {
    Tree treeOfPatients = new Tree();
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
    void tearDown() throws ParseException {
        patient1 = null;
        patient2 = null;
        patient3 = null;
        patient4 = null;
        patient5 = null;
        treeOfPatients = null;
    }

   /* @Test
    void addNode() {
        TreeNode result = treeOfPatients.add(patient1);
        assertEquals(true, result, "result should be true");
    }*/

    @Test
    void find() {
        treeOfPatients.add(patient1);
        treeOfPatients.add(patient2);
        treeOfPatients.add(patient3);
        treeOfPatients.add(patient4);
        treeOfPatients.add(patient5);
        Patient result = treeOfPatients.find(patient3.getPatientIdentity());
        assertEquals(patient3, result, "Patient : Konor GavinThu Nov 13 00:00:00 EST 1997 was expected");
    }
}