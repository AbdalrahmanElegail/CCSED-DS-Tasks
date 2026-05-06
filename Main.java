import java.util.List;
import java.util.Scanner;

/**
 * Entry point — interactive console menu for the Chat System.
 */
public class Main {

    public static void main(String[] args) {
        ChatSystem chatSystem = new ChatSystem();
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        System.out.println("========================================");
        System.out.println("   Welcome to the OOP Chat System!");
        System.out.println("========================================");

        while (running) {
            printMenu();
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    createUser(chatSystem, scanner);
                    break;
                case "2":
                    sendMessage(chatSystem, scanner);
                    break;
                case "3":
                    viewMessages(chatSystem, scanner);
                    break;
                case "4":
                    broadcastMessage(chatSystem, scanner);
                    break;
                case "5":
                    deleteMessage(chatSystem, scanner);
                    break;
                case "6":
                    running = false;
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
        scanner.close();
    }

    // ── Menu ─────────────────────────────────────────────────

    private static void printMenu() {
        System.out.println("\n--- Main Menu ---");
        System.out.println("1. Create User");
        System.out.println("2. Send Message");
        System.out.println("3. View Messages");
        System.out.println("4. Broadcast Message (Admin only)");
        System.out.println("5. Delete a Message");
        System.out.println("6. Exit");
        System.out.print("Choose an option: ");
    }

    // ── 1. Create User ──────────────────────────────────────

    private static void createUser(ChatSystem system, Scanner sc) {
        System.out.println("Select user type:");
        System.out.println("  1. Regular User");
        System.out.println("  2. Admin User");
        System.out.print("Type: ");
        String type = sc.nextLine().trim();

        System.out.print("Enter user name: ");
        String name = sc.nextLine().trim();

        if (name.isEmpty()) {
            System.out.println("Error: name cannot be empty.");
            return;
        }

        if (type.equals("2")) {
            system.createAdmin(name);
        } else {
            system.createUser(name);
        }
    }

    // ── 2. Send Message ─────────────────────────────────────

    private static void sendMessage(ChatSystem system, Scanner sc) {
        System.out.print("Sender name: ");
        String sender = sc.nextLine().trim();
        System.out.print("Receiver name: ");
        String receiver = sc.nextLine().trim();
        System.out.print("Message: ");
        String content = sc.nextLine().trim();

        system.sendMessage(sender, receiver, content);
    }

    // ── 3. View Messages ────────────────────────────────────

    private static void viewMessages(ChatSystem system, Scanner sc) {
        System.out.print("Enter user name to view messages: ");
        String name = sc.nextLine().trim();

        List<Message> msgs = system.getMessagesForUser(name);
        if (msgs.isEmpty()) {
            System.out.println("No messages for " + name + ".");
        } else {
            System.out.println("Messages for " + name + ":");
            for (int i = 0; i < msgs.size(); i++) {
                System.out.println("  [" + i + "] " + msgs.get(i));
            }
        }
    }

    // ── 4. Broadcast ────────────────────────────────────────

    private static void broadcastMessage(ChatSystem system, Scanner sc) {
        System.out.print("Enter admin name: ");
        String name = sc.nextLine().trim();

        User user = system.findUser(name);
        if (user == null) {
            System.out.println("Error: user '" + name + "' not found.");
            return;
        }
        if (!(user instanceof Admin)) {
            System.out.println("Error: '" + name + "' is not an Admin.");
            return;
        }

        System.out.print("Broadcast message: ");
        String content = sc.nextLine().trim();

        ((Admin) user).broadcastMessage(system, content);
    }

    // ── 5. Delete Message ───────────────────────────────────

    private static void deleteMessage(ChatSystem system, Scanner sc) {
        System.out.print("Enter user name: ");
        String name = sc.nextLine().trim();

        List<Message> msgs = system.getMessagesForUser(name);
        if (msgs.isEmpty()) {
            System.out.println("No messages to delete for " + name + ".");
            return;
        }

        System.out.println("Messages for " + name + ":");
        for (int i = 0; i < msgs.size(); i++) {
            System.out.println("  [" + i + "] " + msgs.get(i));
        }

        System.out.print("Enter index of message to delete: ");
        String idxStr = sc.nextLine().trim();
        try {
            int idx = Integer.parseInt(idxStr);
            system.deleteMessage(name, idx);
        } catch (NumberFormatException e) {
            System.out.println("Error: invalid index.");
        }
    }
}
