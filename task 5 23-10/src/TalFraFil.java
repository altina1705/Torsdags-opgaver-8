import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class TalFraFil {
    public static void main(String[] args) {
        int[] talArray = new int[5]; // Vi opretter et array til 5 tal
        int index = 0; // Holder styr på, hvor mange tal vi har læst

        try {
            // Vi forsøger at åbne filen tal.txt
            File fil = new File("tal.txt");
            Scanner filScanner = new Scanner(fil);

            // Læser tallene fra filen
            while (filScanner.hasNextLine()) {
                String linje = filScanner.nextLine();

                // Prøver at konvertere tekst til tal
                int tal = Integer.parseInt(linje);

                // Gemmer tallet i arrayet
                talArray[index] = tal;
                index++;
            }

            filScanner.close();

            // Udskriver tallene, hvis alt gik godt
            System.out.println("Tallene fra filen er:");
            for (int t : talArray) {
                System.out.println(t);
            }

        } catch (FileNotFoundException e) {
            // Fejl: filen blev ikke fundet
            System.out.println("Fejl: Fandt ikke filen 'tal.txt'. Sørg for at filen findes i projektmappen.");

        } catch (ArrayIndexOutOfBoundsException e) {
            // Fejl: der var flere tal end plads i arrayet
            System.out.println("Fejl: Filen indeholder flere tal end forventet. Arrayet har kun plads til 5 tal.");

        } catch (NumberFormatException e) {
            // Fejl: noget i filen kunne ikke konverteres til et tal
            System.out.println("Fejl: Filen indeholder ugyldigt input – kun hele tal er tilladt.");
        }

        System.out.println("Programmet afsluttes.");
    }
}
