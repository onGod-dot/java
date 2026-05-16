public class User implements Person {
    private String name;
    private String grade; 

    public User(String name, String grade) { 
        this.name = name;
        this.grade = grade; 
    }

    public String getName() {
        return name;
    }

    public String getGrade() { 
        return grade;
    }

}
