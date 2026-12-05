package edu.haramaya.cosc3053.day15;

import java.util.List;

public class StreamDemo {

    // Create a Student record
    public record Student(String name, String dept, double gpa) {}

    public static void main(String[] args) {

        // Create a list of students
        List<Student> roster = List.of(
            new Student("Abebe", "CS", 3.85),
            new Student("Kebede", "IS", 3.20),
            new Student("Almaz", "CS", 3.90)
        );

        // Calculate the average GPA of CS students
        double avgGpa = roster.stream()
            .filter(s -> s.dept().equals("CS"))
            .mapToDouble(Student::gpa)
            .average()
            .orElse(0.0);

        System.out.printf("CS Average GPA: %.2f%n", avgGpa);
    }
}