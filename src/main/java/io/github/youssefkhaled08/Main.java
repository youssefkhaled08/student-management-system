package io.github.youssefkhaled08;

public class Main {
    public static void main(String[] args) {
        StudentRepository repo = new StudentRepository();

        repo.addStudent(new Student(1, "Alice", 3.9));
        repo.addStudent(new Student(2, "Bob", 3.2));
        repo.addStudent(new Student(3, "Charlie", 3.7));
        repo.addStudent(new Student(4, "Dina", 2.8));
        repo.addStudent(new Student(5, "Eli", 3.5));

        System.out.println("All students:");
        repo.getAllStudents().forEach(System.out::println);

        System.out.println("\nHonors students (GPA >= 3.5):");
        repo.getHonorsStudents().forEach(System.out::println);

        try {
            System.out.println("\nFound: " + repo.getStudentById(2));
        } catch (StudentNotFoundException e) {
            System.out.println(e.getMessage());
        }

        try {
            repo.getStudentById(999);
        } catch (StudentNotFoundException e) {
            System.out.println("Caught expected error: " + e.getMessage());
        }
    }
}
