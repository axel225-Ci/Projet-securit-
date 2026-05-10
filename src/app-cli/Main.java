import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        PasswordGenerator generator = new PasswordGenerator();

        System.out.println("=== Générateur de Mots de Passe Robustes ===");

        System.out.print("Longueur souhaitée : ");
        int length = scanner.nextInt();

        System.out.print("Inclure des majuscules ? (y/n) : ");
        boolean useUpper = scanner.next().equalsIgnoreCase("y");

        System.out.print("Inclure des chiffres ? (y/n) : ");
        boolean useDigits = scanner.next().equalsIgnoreCase("y");

        System.out.print("Inclure des symboles ? (y/n) : ");
        boolean useSymbols = scanner.next().equalsIgnoreCase("y");

        System.out.print("Nombre de mots de passe à générer (Mode Rafale) : ");
        int count = scanner.nextInt();

        System.out.println("\nRésultats :");
        for (int i = 0; i < count; i++) {
            String pwd = generator.generate(length, useUpper, useDigits, useSymbols);
            System.out.println((i + 1) + ". " + pwd + " [Score: En attente de Docker...]");
        }
    }
}