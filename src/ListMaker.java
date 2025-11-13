import java.util.ArrayList;
import java.util.Scanner;

public class ListMaker {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        ArrayList<String> list = new ArrayList<>();
        boolean done = false;

        do {
            displayList(list);
            String cmd = SafeInput.getRegExString(in, "Enter command [A,D,I,P,Q]", "[AaDdIiPpQq]").toUpperCase();

            switch (cmd) {
                case "A":
                    addItem(in, list);
                    break;
                case "D":
                    deleteItem(in, list);
                    break;
                case "I":
                    insertItem(in, list);
                    break;
                case "P":
                    displayList(list);
                    break;
                case "Q":
                    done = quitConfirm(in);
                    break;
            }
        } while (!done);

        System.out.println("Goodbye!");
    }

    private static void displayList(ArrayList<String> list) {
        System.out.println("\nCurrent List:");
        if (list.isEmpty()) {
            System.out.println("[Empty]");
        } else {
            for (int i = 0; i < list.size(); i++) {
                System.out.printf("%d: %s%n", i + 1, list.get(i));
            }
        }
        System.out.println();
    }

    private static void addItem(Scanner in, ArrayList<String> list) {
        System.out.print("Enter item to add: ");
        String item = in.nextLine();
        list.add(item);
    }

    private static void deleteItem(Scanner in, ArrayList<String> list) {
        if (list.isEmpty()) {
            System.out.println("List is empty. Nothing to delete.");
            return;
        }
        displayList(list);
        int index = SafeInput.getRangedInt(in, "Enter item number to delete", 1, list.size()) - 1;
        list.remove(index);
    }

    private static void insertItem(Scanner in, ArrayList<String> list) {
        System.out.print("Enter item to insert: ");
        String item = in.nextLine();
        int index = SafeInput.getRangedInt(in, "Enter position to insert at", 1, list.size() + 1) - 1;
        list.add(index, item);
    }

    private static boolean quitConfirm(Scanner in) {
        return SafeInput.getYNConfirm(in, "Are you sure you want to quit?");
    }
}

