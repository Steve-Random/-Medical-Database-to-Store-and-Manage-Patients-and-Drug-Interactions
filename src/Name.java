public class Name {

    private String first_name;
    private String last_name;

    public Name(String fname, String lname) {
        first_name = fname;
        last_name = lname;
    }

    public String getFirst_Name() {
        return first_name;
    }

    public String getLast_Name() {
        return last_name;
    }

    public String getFull_Name() {
        return getLast_Name() + " " + getFirst_Name();
    }

    public static boolean match(Name name1, Name name2) {
        return ((name1.getFull_Name().toLowerCase().equals(name2.getFull_Name().toLowerCase())));
    }

    public static boolean isLessThan(Name name1, Name name2) {
        int comp = name1.getLast_Name().compareTo(name2.getLast_Name());

        if (comp < 0) {
            return true;
        } else if (comp > 0) {
            return false;
        } else {
            comp = name1.getFirst_Name().compareTo(name2.getFirst_Name());
            if (comp < 0) {
                return true;
            } else if (comp > 0) {
                return false;
            }
        }
        return false; // Since after all name1 is till not less than name2
    }

    public String toString() {
        return getFull_Name();
    }

}


    /*public static void doUnitTest() {
        Name name1 = new Name("Steve", "Leclerc");
        Name name2 = new Name("John", "Dupain");
        Name name3 = new Name("Steve", "Leclerc");

        // Testing getFirst_Name()
        if (name1.getFirst_Name().equals("Steve") && name2.getFirst_Name().equals("John")) {
            System.out.println("getFirst_Name() is a SUCCESS ");
        } else {
            System.out.println("getFirst_Name() is a FAILURE ");
        }

        // Testing getLast_Name()
        if (name1.getLast_Name().equals("Leclerc") && name2.getLast_Name().equals("Dupain")) {
            System.out.println("getLast_Name() is a SUCCESS ");
        } else {
            System.out.println("getLast_Name() is a FAILURE ");
        }

        // Testing getFull_Name()
        if (name1.getFull_Name().equals("Leclerc Steve") && name2.getFull_Name().equals("Dupain John")) {
            System.out.println("getFull_Name() is a SUCCESS ");
        } else {
            System.out.println("getFull_Name() is a FAILURE ");
        }

        // Testing match()
        if ((match(name1, name2) == false) && (match(name1, name3) == true)) {
            System.out.println("match() is a SUCCESS ");
        } else {
            System.out.println("match() is a FAILURE ");
        }

        // Testing isLessThan()
       if( ( (isLessThan(name1, name2) == false ) ) && ( ( isLessThan(name2, name3) == true ) ) ){
           System.out.println("isLessThan() is a SUCCESS ");
       } else {
           System.out.println("isLessThan() is a FAILURE ");
       }
    }*/

