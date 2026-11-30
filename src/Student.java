
public class Student {

    private String name;
    private String department;
    private String email;
    private String password;

    public Student(String name, String department, String email, String password) {
        this.name = name;
        this.department = department;
        this.email = email;
        this.password = password;
    }

    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }
}
