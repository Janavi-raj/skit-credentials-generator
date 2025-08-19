package credentialgenarator;

import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class CredentialService {

    private static final String UPPER = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    private static final String LOWER = "abcdefghijklmnopqrstuvwxyz";
    private static final String DIGIT = "0123456789";
    private static final String SPECIAL = "@#$%^&*()-_=+[]{}:;,.!?";
    private static final SecureRandom RAND = new SecureRandom();

    /**
     * Builds email as: firstnamelastname@{dept}.skit.ac.in
     * - Lowercases
     * - Strips non-letter characters from names to keep emails tidy
     */
    public String generateEmailAddress(Employee emp, Department dept) {
        String first = sanitizeLetters(emp.getFirstName()).toLowerCase();
        String last  = sanitizeLetters(emp.getLastName()).toLowerCase();
        return first + last + "@" + dept.subdomain() + ".skit.ac.in";
    }

    /**
     * Generates a strong password ensuring at least one char from each class:
     * upper, lower, digit, special. Default length guidance: 12+.
     */
    public String generatePassword(int length) {
        if (length < 8) length = 8; // minimum sensible length

        List<Character> chars = new ArrayList<>();

        // Ensure at least one from each category
        chars.add(randomChar(UPPER));
        chars.add(randomChar(LOWER));
        chars.add(randomChar(DIGIT));
        chars.add(randomChar(SPECIAL));

        String all = UPPER + LOWER + DIGIT + SPECIAL;

        // Fill the rest
        for (int i = chars.size(); i < length; i++) {
            chars.add(randomChar(all));
        }

        // Shuffle to avoid predictable placement
        Collections.shuffle(chars, RAND);

        // Build string
        StringBuilder sb = new StringBuilder(length);
        for (char c : chars) sb.append(c);
        return sb.toString();
    }

    public void showCredentials(Employee emp) {
        System.out.println("Dear " + emp.getFirstName() + " your generated credentials are as follows:");
        System.out.println("Email ---> " + emp.getEmail());
        System.out.println("Password ---> " + emp.getPassword());
    }

    private static char randomChar(String source) {
        return source.charAt(RAND.nextInt(source.length()));
    }

    private static String sanitizeLetters(String s) {
        return s == null ? "" : s.replaceAll("[^A-Za-z]", "");
    }
}
