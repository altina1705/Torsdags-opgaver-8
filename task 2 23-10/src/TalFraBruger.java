import java.util.Scanner;

public class TalFraBruger {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int fødselsår = 0; // Her gemmer vi brugerens fødselsår
        boolean gyldigtInput = false; // Vi bruger en boolean til at gentage, indtil input er korrekt

        while (!gyldigtInput) {
            System.out.println("Indtast dit fødselsår:");

            String input = scanner.nextLine();

            try {
                // Vi forsøger at konvertere tekst til tal
                fødselsår = Integer.parseInt(input);
                gyldigtInput = true; // hvis det lykkes, stopper vi løkken
            } catch (NumberFormatException e) {
                // Hvis brugeren skriver noget forkert, fanges fejlen her
                System.out.println("Fejl: Du skal indtaste et helt tal. Prøv igen.");
            }
        }

        int alder = 2025 - fødselsår;
        // Vi beregner alderen ud fra det indtastede år
        System.out.println("Du er cirka " + alder + " år gammel.");
    }
}
