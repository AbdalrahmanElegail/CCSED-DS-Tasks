import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Manages users and messages — the core system controller.
 * Uses ArrayList collections for data management.
 */
public class ChatSystem {
    private List<User> users;
    private List<Message> messages;

    public ChatSystem() {
        users = new ArrayList<>();
        messages = new ArrayList<>();
    }

    // ── User management ──────────────────────────────────────

    public User createUser(String name) {
        if (findUser(name) != null) {
            System.out.println("Error: user '" + name + "' already exists.");
            return null;
        }
        User user = new User(name);
        users.add(user);
        System.out.println("Regular user '" + name + "' created.");
        return user;
    }

    public Admin createAdmin(String name) {
        if (findUser(name) != null) {
            System.out.println("Error: user '" + name + "' already exists.");
            return null;
        }
        Admin admin = new Admin(name);
        users.add(admin);
        System.out.println("Admin user '" + name + "' created.");
        return admin;
    }

    public User findUser(String name) {
        for (User u : users) {
            if (u.getName().equalsIgnoreCase(name)) {
                return u;
            }
        }
        return null;
    }

    public List<User> getUsers() {
        return users;
    }

    // ── Messaging ────────────────────────────────────────────

    public boolean sendMessage(String senderName, String receiverName, String content) {
        User sender = findUser(senderName);
        User receiver = findUser(receiverName);

        if (sender == null) {
            System.out.println("Error: sender '" + senderName + "' not found.");
            return false;
        }
        if (receiver == null) {
            System.out.println("Error: receiver '" + receiverName + "' not found.");
            return false;
        }

        Message msg = new Message(senderName, receiverName, content);
        messages.add(msg);
        receiver.addMessage(msg);
        System.out.println("Message sent from " + senderName + " to " + receiverName + ".");
        return true;
    }

    public List<Message> getMessagesForUser(String name) {
        User user = findUser(name);
        if (user == null) {
            System.out.println("Error: user '" + name + "' not found.");
            return new ArrayList<>();
        }
        return user.getMessages();
    }

    public boolean deleteMessage(String userName, int index) {
        User user = findUser(userName);
        if (user == null) {
            System.out.println("Error: user '" + userName + "' not found.");
            return false;
        }
        List<Message> inbox = user.getMessages();
        if (index < 0 || index >= inbox.size()) {
            System.out.println("Error: invalid message index.");
            return false;
        }
        Message removed = inbox.remove(index);
        messages.remove(removed);
        System.out.println("Message deleted.");
        return true;
    }
}
