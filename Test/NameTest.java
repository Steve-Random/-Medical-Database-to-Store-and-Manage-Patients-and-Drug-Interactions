import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class NameTest {

    Name name1, name2, name3;
@BeforeEach
   void setUp() {
        name1 = new Name("Steve", "Leclerc");
        name2 = new Name("John", "Dupain");
        name3 = new Name("Steve", "Leclerc");
    }
@AfterEach
   void tearDown() {
        name1 = null;
        name2 = null;
        name3 = null;
    }

    @Test
    void getFirst_Name() {
        String result = name1.getFirst_Name();
        assertEquals("Steve", result, "First name should be: Steve");
    }

    @Test
    void getLast_Name() {
        String result = name1.getLast_Name();
        assertEquals("Leclerc", result, "First name should be: Leclerc");
    }

    @Test
    void getFull_Name() {
        String result = name1.getFull_Name();
        assertEquals("Leclerc Steve", result, "First name should be: Leclerc Steve");
    }

    @Test
    void match() {
        boolean result = !( Name.match(name1, name2)) && ( Name.match(name1, name3) );
        assertEquals(true, result, "match result should be: true");
    }

    @Test
    void isLessThan() {
        boolean result = !( Name.isLessThan(name1, name2)) && !( Name.isLessThan(name1, name3) );
        assertEquals(true, result, "match result should be: true");
    }
    
}