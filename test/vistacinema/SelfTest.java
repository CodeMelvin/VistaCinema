package vistacinema;

/**
 * Lightweight automated tests (no JUnit / no external libraries).
 * Run from the project root with:  ant verify
 */
public class SelfTest {

    public static void main(String[] args) {
        boolean ok = true;

        String stored = PasswordUtil.hash("secret123");
        ok &= check("password hash round-trip", PasswordUtil.verify("secret123", stored));
        ok &= check("password hash rejects wrong password", !PasswordUtil.verify("wrong", stored));
        ok &= check("password hash uses salt+hash format", stored.matches("^[0-9a-f]{32}:[0-9a-f]{64}$"));
        ok &= check("two hashes of same password differ (salt)", !stored.equals(PasswordUtil.hash("secret123")));

        ok &= check("email validation accepts valid email", ValidationUtil.isValidEmail("user@example.com"));
        ok &= check("email validation rejects invalid email", !ValidationUtil.isValidEmail("not-an-email"));
        ok &= check("email validation rejects missing domain", !ValidationUtil.isValidEmail("user@localhost"));

        ok &= check("password validation accepts >=6 chars", ValidationUtil.isValidPassword("abcdef"));
        ok &= check("password validation rejects short password", !ValidationUtil.isValidPassword("123"));

        if (ok) {
            System.out.println("ALL TESTS PASSED");
        } else {
            System.out.println("SOME TESTS FAILED");
            System.exit(1);
        }
    }

    private static boolean check(String name, boolean result) {
        System.out.println((result ? "PASS" : "FAIL") + " - " + name);
        return result;
    }
}
