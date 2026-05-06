/**
 * Admin user — extends User and demonstrates inheritance + polymorphism.
 * Has additional capability: broadcasting messages to all users.
 */
public class Admin extends User {

    public Admin(String name) {
        super(name);
    }

    /**
     * Overrides getRole() to return "Admin" (polymorphism).
     */
    @Override
    public String getRole() {
        return "Admin";
    }

    /**
     * Broadcasts a message to every other user in the chat system.
     * This is the extra feature for the project.
     */
    public void broadcastMessage(ChatSystem system, String content) {
        for (User user : system.getUsers()) {
            if (!user.getName().equals(this.getName())) {
                system.sendMessage(this.getName(), user.getName(), content);
            }
        }
        System.out.println("Broadcast sent to all users from " + getName() + ".");
    }
}
