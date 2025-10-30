import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MedicineDosageTest {
    MedicineDosage medDosage;

    @BeforeEach
    void setUp() {
        medDosage = new MedicineDosage( 10 );
    }

    @AfterEach
    void tearDown() {
        medDosage = null;
    }

    @Test
    void getMedecineDosage() {
        int result = medDosage.getMedecineDosage();
        assertEquals( 10, result, "The dosage expected is: 10");
    }
}