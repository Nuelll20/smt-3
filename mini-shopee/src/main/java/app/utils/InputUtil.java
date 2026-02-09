package app.utils;

import java.util.Scanner;

/**
 * InputUtil — helper input CLI dengan validasi dasar.
 */
public class InputUtil {
    private static final Scanner sc = new Scanner(System.in);

    public static String ask(String prompt) {
        System.out.print(prompt);
        return sc.nextLine().trim();
    }

    public static int askInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String s = sc.nextLine().trim();
            try {
                return Integer.parseInt(s);
            } catch (NumberFormatException e) {
                System.out.println("Masukkan angka yang valid.");
            }
        }
    }

    public static int askIntRange(String prompt, int min, int max) {
        while (true) {
            int v = askInt(prompt);
            if (v < min || v > max) {
                System.out.printf("Nilai harus antara %d - %d%n", min, max);
            } else
                return v;
        }
    }

    public static boolean askYesNo(String prompt) {
        while (true) {
            String s = ask(prompt + " (y/n): ");
            if (s.equalsIgnoreCase("y"))
                return true;
            if (s.equalsIgnoreCase("n"))
                return false;
            System.out.println("Jawab dengan y atau n.");
        }
    }

    public static void pause(String msg) {
        System.out.print(msg);
        sc.nextLine();
    }
}