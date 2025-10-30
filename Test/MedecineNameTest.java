import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.text.ParseException;

import static org.junit.jupiter.api.Assertions.*;

class MedecineNameTest {
    MedecineName medName1;

    @BeforeEach
    void setUp() throws ParseException {
       medName1 = new MedecineName( "Sucrodinol");
    }

    @AfterEach
    void tearDown() {
        medName1 = null;
    }

    @Test
    void getMedicineName() {
        String result = medName1.getMedicineName();
        assertEquals("Sucrodinol", result, "The name expected is: Sucrodinol");
    }
}