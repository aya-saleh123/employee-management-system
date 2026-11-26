package src.Frontend.settingspanel;

/**
 * Minimal in-memory account holder so the Settings page can support
 * "Change password" until real authentication exists.
 *
 * The password resets to the demo value every time the app restarts.
 * Replace the body of these methods with real persistence later and
 * the UI will not need to change.
 */
public final class AccountStore {

    private static String password = "admin123";

    private AccountStore() {
    }

    public static boolean verify(String attempt) {
        return password.equals(attempt);
    }

    public static void changePassword(String newPassword) {
        password = newPassword;
    }
}