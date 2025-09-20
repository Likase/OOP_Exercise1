public class Student {
    private int studentId;
    private String name;
    private String email;

    public Student(int studentId, String name, String email) {
        this.studentId = studentId;
        this.name = name;
        this.email = email;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getEmail() {
        return email;
    }

    public void setEmail(String newEmail) {
        if (newEmail != null && email.contains("@")) {
            this.email = newEmail;
        } else {
            System.out.println("Invalid Email");
        }
    }
}
