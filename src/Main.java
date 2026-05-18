import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Vigenere šifravimo ir dešifravimo sistema ===");
        System.out.println("1 - Šifruoti (pagrindinis režimas)");
        System.out.println("2 - Dešifruoti (pagrindinis režimas)");
        System.out.println("3 - Šifruoti (ASCII režimas)");
        System.out.println("4 - Dešifruoti (ASCII režimas)");
        System.out.print("Pasirinkite veiksmą: ");

        String choice = scanner.nextLine();

        System.out.print("Įveskite tekstą: ");
        String text = scanner.nextLine();

        System.out.print("Įveskite raktą: ");
        String key = scanner.nextLine();

        try {
            switch (choice) {
                case "1":
                    InputValidator.validateAlphabetModeKey(key);
                    System.out.println("Užšifruotas tekstas: " + AlphabetVigenere.encrypt(text, key));
                    break;

                case "2":
                    InputValidator.validateAlphabetModeKey(key);
                    System.out.println("Dešifruotas tekstas: " + AlphabetVigenere.decrypt(text, key));
                    break;

                case "3":
                    InputValidator.validateAsciiModeKey(key);
                    System.out.println("Užšifruotas tekstas: " + AsciiVigenere.encrypt(text, key));
                    break;

                case "4":
                    InputValidator.validateAsciiModeKey(key);
                    System.out.println("Dešifruotas tekstas: " + AsciiVigenere.decrypt(text, key));
                    break;

                default:
                    System.out.println("Neteisingas pasirinkimas.");
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Klaida: " + e.getMessage());
        }

        scanner.close();
    }
}