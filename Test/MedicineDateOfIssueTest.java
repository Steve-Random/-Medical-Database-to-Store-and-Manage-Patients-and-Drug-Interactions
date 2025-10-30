import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.text.ParseException;
import java.util.Date;

import static org.junit.jupiter.api.Assertions.*;

class MedicineDateOfIssueTest {
    MedicineDateOfIssue medIssuedate;

    @BeforeEach
    void setUp() throws ParseException {
        medIssuedate = new MedicineDateOfIssue( "1997-07-30");
    }

    @AfterEach
    void tearDown() {
        medIssuedate = null;
    }

    @Test
    void getIssuedDate() throws ParseException {
        String result = medIssuedate.getIssuedDate().toString();
        assertEquals( (new MedicineDateOfIssue( "1997-07-30")).toString(), result);
    }

}