import java.util.ArrayList;
import java.util.List;

/**
 * Base class representing a chat user.
 * Demonstrates encapsulation with private fields and public accessors.
 */
public class User {
    private String name;
    private List<Message> receivedMessages;

    public User(String name) {
        this.name = name;
        this.receivedMessages = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    /**
     * Returns the role of this user. Overridden by subclasses (polymorphism).
     */
    public String getRole() {
        return "Regular";
    }

    public void addMessage(Message msg) {
        receivedMessages.add(msg);
    }

    public List<Message> getMessages() {
        return receivedMessages;
    }

    @Override
    public String toString() {
        return name + " (" + getRole() + ")";
    }
}
