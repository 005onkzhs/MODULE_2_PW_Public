import java.util.ArrayList;
import java.util.List;

class User {
    String name;
    String email;
    String role;
    User(String name, String email, String role) {
        this.name = name;
        this.email = email;
        this.role = role;
    }
}
class UserManager {
    private List<User> users = new ArrayList<>();
    void addUser(User user) {
        users.add(user);
        System.out.println("User added");
    }
    void updateUser(int index, User updatedUser) {
        users.set(index, updatedUser);
        System.out.println("User updated");
    }
    void removeUser(int index) {
        users.remove(index);
        System.out.println("User removed");
    }
}

public class Task1 {
    public static void main(String[] args) {
        UserManager manager = new UserManager();

        User user1 = new User("Pocahontas", "pocimon.eglandiot@gmail.com", "Princess with tragic end");
        User user2 = new User("Batman", "darkprince.bat@gmail.com", "Powerless Vigilante and dad for too mane kids");

        manager.addUser(user1);
        manager.addUser(user2);

        User updated = new User("Pocahontas", "pocimon.eglandiot@gmail.com", "Princess from reality");
        manager.updateUser(0, updated);

        manager.removeUser(1);
    }
}
