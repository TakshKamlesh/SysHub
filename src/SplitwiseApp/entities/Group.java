package SplitwiseApp.entities;

import java.util.List;

public class Group {

    private List<User> users;

    public List<User> getUsers() {
        return users;
    }

    public void setUsers(List<User> users) {
        this.users = users;
    }

    public void addUser(User user) {
        if (users != null) {
            users.add(user);
        }
    }

    public void removeUser(User user) {
        if (users != null) {
            users.remove(user);
        }
    }
}
