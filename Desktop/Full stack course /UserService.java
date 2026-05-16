public class UserService {
    private static java.util.Map<String, User> users = new java.util.HashMap<>();

    public void addUser(String name, String grade) {
        User user = new User(name, grade); 
        users.put(name, user); 
    }
}
