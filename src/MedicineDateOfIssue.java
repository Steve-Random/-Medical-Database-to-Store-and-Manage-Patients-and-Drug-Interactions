import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
public class MedicineDateOfIssue {

    private Date dateOfIssued;
    private SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");

    public MedicineDateOfIssue( String date) throws ParseException {
        dateOfIssued = dateFormat.parse( date );
    }

    public Date getIssuedDate(){
        return dateOfIssued;
    }

    public String toString(){
        return dateOfIssued.toString();
    }

}
