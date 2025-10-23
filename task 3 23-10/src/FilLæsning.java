import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class FilLæsning {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean filFundet = false; // Vi bruger denne til at gentage indtil filen findes

        while (!filFundet) {
            System.out.println("Indtast filnavn (fx findes.txt):");
            String filnavn = scanner.nextLine();

            try {
                // Vi forsøger at åbne filen
                File fil = new File(filnavn);
                Scanner filScanner = new Scanner(fil);

                System.out.println("\nIndholdet af filen:");
                // Vi læser filen linje for linje
                while (filScanner.hasNextLine()) {
                    System.out.println(filScanner.nextLine());
                }
                filScanner.close();

                filFundet = true; // Filen blev fundet, så vi stopper løkken

            } catch (FileNotFoundException e) {
                // Hvis filen ikke findes, fanges fejlen her
                System.out.println("Fejl: Fandt ikke filen '" + filnavn + "'. Prøv igen.\n");
            }
        }

        System.out.println("\nProgrammet er færdigt.");
    }
}
