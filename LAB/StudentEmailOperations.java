import java.util.Scanner;

public class StudentEmailOperations {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter email address: ");
        String rawEmail = sc.nextLine();

        // 9. Remove leading and trailing spaces
        String email = rawEmail.trim();
        System.out.println("Trimmed email: " + email);

        // 1. Length of the email address
        System.out.println("Length: " + email.length());

        // 2. Extract username (before @)
        int atIndex = email.indexOf('@');
        String username = email.substring(0, atIndex);
        System.out.println("Username: " + username);

        // 3. Extract domain (after @) and verify with "bmsce.ac.in"
        String domain = email.substring(atIndex + 1);
        System.out.println("Domain: " + domain);
        if (domain.equals("bmsce.ac.in")) {
            System.out.println("Valid BMSCE email.");
        } else {
            System.out.println("Not a BMSCE email.");
        }

        // 4. Convert to lowercase
        String lowerEmail = email.toLowerCase();
        System.out.println("Lowercase email: " + lowerEmail);

        // 5. Check prefix
        System.out.print("Enter prefix to check: ");
        String prefix = sc.nextLine();
        if (email.startsWith(prefix)) {
            System.out.println("Email starts with " + prefix);
        } else {
            System.out.println("Email does not start with " + prefix);
        }

        // 6. Check if email ends with "bmsce.ac.in"
        System.out.println("Ends with bmsce.ac.in: " + email.endsWith("bmsce.ac.in"));

        // 7. Replace domain
        String newEmail = email.replace("bmsce.ac.in", "cse.bmsce.ac.in");
        System.out.println("Updated email: " + newEmail);

        // 8. Check if email contains a sequence
        System.out.print("Enter sequence to search: ");
        String seq = sc.nextLine();
        System.out.println("Contains '" + seq + "': " + email.contains(seq));

        // 10. Compare two email addresses ignoring case
        System.out.print("Enter second email to compare: ");
        String email2 = sc.nextLine();
        if (email.equalsIgnoreCase(email2)) {
            System.out.println("Both emails are identical.");
        } else {
            System.out.println("Emails are different.");
        }

        sc.close();
        System.out.println("Bharath U\n1WN52CS051");
    }
}
