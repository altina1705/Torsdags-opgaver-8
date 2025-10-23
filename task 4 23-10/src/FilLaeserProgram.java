import java.io.FileNotFoundException;
import java.util.Scanner;

public class FilLaeserProgram {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        FileIO fileIO = new FileIO();
        boolean filFundet = false; //  gentager indtil der gives et gyldigt filnavn

        while (!filFundet) {
            System.out.println("Indtast filnavn (fx findes.txt):");
            String filnavn = scanner.nextLine();

            try {
                // Kalder metoden i FileIO – kan kaste en fejl
                String indhold = fileIO.laesFilIndhold(filnavn);

                // Hvis ingen fejl opstod, printes filens indhold
                System.out.println("\nIndholdet af filen:");
                System.out.println(indhold);
                filFundet = true;

            } catch (FileNotFoundException e) {
                // Fejlen håndteres her – brugeren bedes prøve igen
                System.out.println("Fejl: Fandt ikke filen '" + filnavn + "'. Prøv igen.\n");
            }
        }

        System.out.println("Programmet er færdigt.");
    }
}
