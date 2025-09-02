package SplitwiseApp.entities;

public class User {

    private static int idCounter = 0;
    private String name;
    private int id;

    public User(String name) {
        this.id = idCounter++;
        this.name = name;
    }
}
