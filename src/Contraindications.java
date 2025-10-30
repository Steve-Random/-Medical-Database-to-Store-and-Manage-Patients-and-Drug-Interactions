import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.text.ParseException;
import java.util.Scanner;

public class Contraindications {

    public Contraindications() {

    }

    private Interactions[] contraindicatedList = new  Interactions[10000];

    public boolean add(String nameOfTextFile) throws FileNotFoundException {
        return addFromCVS(nameOfTextFile);
    }

    private boolean addFromCVS(String nameOfTextFile) throws FileNotFoundException {
        boolean result = true;
        File file = new File(nameOfTextFile);
        Scanner scanner = null;
        try {
            scanner = new Scanner(file);
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                String[] token = line.split(",");

                 Interactions interaction = new Interactions(token[0], token[1]);
                int index = makeHashCode( concantenatePrName(token[0], token[1]) ) % contraindicatedList.length;

                while ( ( index < contraindicatedList.length-1) && (contraindicatedList[index] != null) ) {
                    index++;
                    if( index >= contraindicatedList.length){
                        index = 0;
                    }
                }
                contraindicatedList[index] = interaction;
            }

        } catch (IOException e) {
            e.printStackTrace();
            result = false;
        }
        return result;
    }


    public boolean findContraindication(String prName1, String prName2) {
        int index = makeHashCode(concantenatePrName(prName1, prName2)) % contraindicatedList.length;
        while ( contraindicatedList[index]!= null) {
            if (contraindicatedList[index].match(prName1, prName2)) {
                return true;
            }
            index++;
            }
            if (index >= contraindicatedList.length) {
               index = 0;
            }
        return false;
    }

    private int makeHashCode(String prName) {
        int len = prName.length();
        long hashCode = 0;
        byte by = (byte) prName.charAt(0);
        hashCode |= by;
        by = (byte) prName.charAt(len / 3);
        hashCode = ((long) by) << 8;
        by = (byte) prName.charAt((2 * len) / 3);
        hashCode = ((long) by) << 16;
        by = (byte) prName.charAt(len - 1);
        hashCode = ((long) by) << 24;
        return (int) hashCode;
    }

    private String concantenatePrName(String prName1, String prName2) {
        int comp = prName1.compareTo(prName2);
        if (comp < 0) {
            return prName1 + "#" + prName2;
        } else if (comp > 0) {
            return prName2 + "#" + prName1;
        } else return prName1 + "#" + prName2;
    }

    static class Interactions {
        public String prName1;
        public String prName2;

        public Interactions(String medName1, String medName2) {
            prName1 = medName1;
            prName2 = medName2;
        }

        public boolean match(String prName11, String prName22) {
            return ((prName11.equals(prName1)) && (prName22.equals(prName2))) || ((prName11.equals(prName2)) && (prName22.equals(prName1)));
        }
    }
}

