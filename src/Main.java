public class Main {
    public static void main(String[] args) {
        Student undergrad = new Student(101, "Alice", "alice@school.com");
        GraduateStudent graduateStudent = new GraduateStudent(202, "Bob", "bob@school.com", "Quantum Computing");
        System.out.println("Grad Student name: "+graduateStudent.getName());
        System.out.println("Grad Student thesis: "+graduateStudent.getThesisTopic());
    }
}
