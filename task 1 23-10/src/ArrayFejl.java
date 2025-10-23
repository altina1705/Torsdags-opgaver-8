public class ArrayFejl {

    public static void printTreForsteElementer(String[] array) {
        try {
            // forsøger at udskrive de tre første elementer
            System.out.println("Første element: " + array[0]);
            System.out.println("Andet element: " + array[1]);
            System.out.println("Tredje element: " + array[2]);
        } catch (ArrayIndexOutOfBoundsException e) {
            // "Der opstod en fejl, fordi arrayet ikke har nok elementer"
            System.out.println("Fejl: Der er ikke tre elementer i arrayet.");
        }
        // Metoden fortsætter, selvom der opstod en fejl
        System.out.println("Færdig med at printe array.\n");
    }

    public static void main(String[] args) {
        // "Vi laver to arrays – et med fire navne og et med to"
        String[] navne1 = {"Anna", "Bob", "Clara", "David"};
        String[] navne2 = {"Eva", "Frank"};

        // Første kald virker fint
        printTreForsteElementer(navne1);

        // Andet kald kaster fejl, men vi håndterer det med try-catch
        printTreForsteElementer(navne2);
    }
}
