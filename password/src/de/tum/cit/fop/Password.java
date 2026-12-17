package de.tum.cit.fop;

import java.util.Scanner;

public class Password {
    private String password;
    private int length;
    private boolean isStrong;
    private boolean upperCase;
    private boolean lowerCase;
    private boolean special;

    public Password(String password) {
        this.password = password;
        this.length = password.length();
        this.isStrong = false;
        this.upperCase = false;
        this.lowerCase = false;
        this.special = false;
    }

    public String getPassword() {
        return password;
    }

    public int getLength() {
        return length;
    }

    public boolean isStrong() {
        return isStrong;
    }

    public boolean isUpperCase() {
        return upperCase;
    }

    public boolean isLowerCase() {
        return lowerCase;
    }

    public boolean isSpecial() {
        return special;
    }

    public boolean checkStrength() {
        upperCase = false;
        lowerCase = false;
        special = false;

        upperCase = checkForUpperCase(password);
        lowerCase = checkForLowerCase(password);
        special = checkForSpecial(password);

        return upperCase && lowerCase && special;
    }

    public void strengthenPassword()
            throws UpperCaseNotFoundException,
            LowerCaseNotFoundException,
            SpecialCharNotFoundException {

        isStrong = checkStrength();

        if (!upperCase) {
            throw new UpperCaseNotFoundException();
        }

        if (!lowerCase) {
            throw new LowerCaseNotFoundException();
        }

        if (!special) {
            throw new SpecialCharNotFoundException();
        }

        System.out.println(
                "Your Password: " + passwordHidden() + " is strong enough.");
    }

    public static Password createStrongPassword() {
        System.out.println(
                "Create a strong password, which contains at least:\n"
                        + " One uppercase letter,\n"
                        + " One lowercase letter and\n"
                        + " One of the following special characters: ~ ? ! @ # $");

        System.out.println("Password:");
        Password enteredPassword = new Password(readLineFromConsole());

        try {
            enteredPassword.strengthenPassword();
        } catch (UpperCaseNotFoundException e) {
            System.out.println(e);
        } catch (LowerCaseNotFoundException e) {
            System.out.println(e);
        } catch (SpecialCharNotFoundException e) {
            System.out.println(e);
        } finally {
            if (enteredPassword.isStrong()) {
                System.out.println("Great job!");
            } else {
                System.out.println("Keep on trying.");
            }
        }

        return enteredPassword;
    }

    public String passwordHidden() {
        if (password.isEmpty()) {
            return "";
        }

        return password.charAt(0)
                + "\u2022".repeat(Math.max(0, length - 1));
    }

    public static boolean checkForLowerCase(String password) {
        return password.matches("(?s).*[a-z].*");
    }

    public static boolean checkForUpperCase(String password) {
        return password.matches("(?s).*[A-Z].*");
    }

    public static boolean checkForSpecial(String password) {
        return password.matches("(?s).*[+~?!@#$%^&*()_-].*");
    }

    public static String readLineFromConsole() {
        return new Scanner(System.in).nextLine();
    }

    public static void main(String[] args) {
        createStrongPassword();
    }
}