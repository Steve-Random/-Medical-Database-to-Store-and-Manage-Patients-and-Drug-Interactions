import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PrescriberTest {
    Prescriber prescriber;

    @BeforeEach
    void setUp() {
        prescriber = new Prescriber( "Pitfall");
    }

    @AfterEach
    void tearDown() {
        prescriber = null;
    }

    @Test
    void getPrescriberName() {
        String result = prescriber.getPrescriberName();
        assertEquals( "Pitfall", result, " The prescriber name expected is: Pitfall");
    }
}