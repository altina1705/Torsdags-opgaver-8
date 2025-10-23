import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class FileIO {

    // Metoden kaster fejl videre til den der kalder den
    public String laesFilIndhold(String filnavn) throws FileNotFoundException {
        // Opretter en Scanner til at læse fra filen
        Scanner filScanner = new Scanner(new File(filnavn));

        StringBuilder indhold = new StringBuilder();
        // Læser filen linje for linje og gemmer i en StringBuilder
        while (filScanner.hasNextLine()) {
            indhold.append(filScanner.nextLine()).append("\n");
        }

        filScanner.close();
        // Returnerer hele filens indhold som én samlet tekst
        return indhold.toString();
    }
}
