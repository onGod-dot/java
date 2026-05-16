public class TestUserLogin {
    public static void main(String[] args) {
        User user = new User("Kofi", "A"); // Updated to include grade
        System.out.println("Name: " + user.getName() + ", Grade: " + user.getGrade());
    }
}
