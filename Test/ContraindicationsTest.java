import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.FileNotFoundException;

import static org.junit.jupiter.api.Assertions.*;

class ContraindicationsTest {
    Contraindications contraindicationsList = new Contraindications();
    @BeforeEach
    void setUp() {

    }

    @AfterEach
    void tearDown() {
        contraindicationsList = null;
    }

    @Test
    void add() throws FileNotFoundException {
        boolean result = contraindicationsList.add("interactions.csv");
        assertTrue(result);
    }

    @Test
    void findContraindication() throws FileNotFoundException {
        contraindicationsList.add("interactions.csv");
        boolean result = contraindicationsList.findContraindication("sucrostat","chloradrine");
        assertTrue(result);
    }
}