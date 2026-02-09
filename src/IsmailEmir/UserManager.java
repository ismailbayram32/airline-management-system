package IsmailEmir;

import java.util.List;

public class UserManager {
    private List<User> users;
 
    public UserManager() {
        this.users = DataManager.loadUsers();
 
        if (users.isEmpty()) {
            users.add(new Admin("1", "admin", "admin", "1234"));
            users.add(new Passenger("3", "yolcu", "yolcu", "1234", "asdadasdsa"));
            DataManager.saveUsers(users);
        }
    }
 
    public void addUser(User u) {
        users.add(u);
        DataManager.saveUsers(users);
    }
 
    public void deleteUser(String id) {
        users.removeIf(u -> u.getId().equals(id));
        DataManager.saveUsers(users);
    }
 
    public User validateLogin(String id, String pass) {
        for (User u : users) {
            if (u.getId().equals(id) && u.getPassword().equals(pass)) {
                return u;
            }
        }
        return null;
    }
 
    public List<User> getUsers() { return users; }
    
    public User checkLogin(String id, String password) {
        for (User u : users) {
            if (u.getId().equals(id) && u.getPassword().equals(password)) {
                return u;
            }
        }
        return null;
    }
}