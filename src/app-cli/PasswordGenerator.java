import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class PasswordGenerator {
    private static final String LOWER = "abcdefghijklmnopqrstuvwxyz";
    private static final String UPPER = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    private static final String DIGITS = "0123456789";
    private static final String SYMBOLS = "!@#$%^&*()-_=+[]{}|;:,.<>?";

    public String generate(int length, boolean useUpper, boolean useDigits, boolean useSymbols) {
        StringBuilder characterPool = new StringBuilder(LOWER);
        List<Character> passwordChars = new ArrayList<>();
        SecureRandom random = new SecureRandom();

        // On s'assure d'avoir au moins UN caractère de chaque type demandé
        if (useUpper) {
            characterPool.append(UPPER);
            passwordChars.add(UPPER.charAt(random.nextInt(UPPER.length())));
        }
        if (useDigits) {
            characterPool.append(DIGITS);
            passwordChars.add(DIGITS.charAt(random.nextInt(DIGITS.length())));
        }
        if (useSymbols) {
            characterPool.append(SYMBOLS);
            passwordChars.add(SYMBOLS.charAt(random.nextInt(SYMBOLS.length())));
        }

        // On complète le reste de la longueur demandée
        for (int i = passwordChars.size(); i < length; i++) {
            passwordChars.add(characterPool.charAt(random.nextInt(characterPool.length())));
        }

        // On mélange pour que les premiers caractères ne soient pas prévisibles
        Collections.shuffle(passwordChars, random);

        StringBuilder finalPassword = new StringBuilder();
        for (char c : passwordChars) {
            finalPassword.append(c);
        }
        return finalPassword.toString();
    }
}