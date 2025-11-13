import java.util.Scanner;

public class SafeInput {
    public static String getRegExString(Scanner pipe, String prompt, String regEx) {
        String input;
        boolean valid;
        do {
            System.out.print(prompt + ": ");
            input = pipe.nextLine();
            valid = input.matches(regEx);
            if (!valid) {
                System.out.println("Invalid input. Try again.");
            }
        } while (!valid);
        return input;
    }

    public static int getRangedInt(Scanner pipe, String prompt, int low, int high) {
        int value = 0;
        boolean valid = false;
        do {
            System.out.print(prompt + " [" + low + "-" + high + "]: ");
            if (pipe.hasNextInt()) {
                value = pipe.nextInt();
                pipe.nextLine(); // clear buffer
                if (value >= low && value <= high) {
                    valid = true;
                } else {
                    System.out.println("Input out of range.");
                }
            } else {
                System.out.println("Invalid input. Not an integer.");
                pipe.nextLine(); // clear buffer
            }
        } while (!valid);
        return value;
    }

    public static boolean getYNConfirm(Scanner pipe, String prompt) {
        String input;
        do {
            System.out.print(prompt + " [Y/N]: ");
            input = pipe.nextLine().trim().toUpperCase();
        } while (!input.equals("Y") && !input.equals("N"));
        return input.equals("Y");
    }
}