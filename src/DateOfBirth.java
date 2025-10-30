
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class DateOfBirth {
    private Date date_of_birth;
    SimpleDateFormat dateformatter = new SimpleDateFormat("dd-MM-yyyy");

    public DateOfBirth(String dob) throws ParseException {
        date_of_birth = dateformatter.parse(dob);
    }

    public String getDate_of_birth_for_CVS() {
        return  dateformatter.format( date_of_birth);
    }

    public String toString() {
        return date_of_birth.toString();
    }
}

/*    try {
String strTest = new String("1969-07-20");
SimpleDateFormat dateFormatter = new SimpleDateFormat("yyyy-mm-dd");
Date date = dateFormatter.parse(strTest);
        System.out.println("The date is: " + date.toString());

String strOut = dateFormatter.format(date);
        System.out.println(strOut);

        if (strTest.equals(strOut)) {
        System.out.println("Formatted string matches input");
        } else {
                System.out.println("ERROR: Formatted string does not match input");
        }
                }
                catch  ( java.text.ParseException ex )  {
        }
        }*/
