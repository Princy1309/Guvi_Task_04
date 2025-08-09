package question_4;

import java.util.HashMap;
import java.util.Scanner;

public class StudentGrades {
    private HashMap<String, Integer> grades = new HashMap<>();

    public void addStudent(String name, int grade) {
        grades.put(name, grade);
        System.out.println("Student added: " + name);
    }

    public void removeStudent(String name) {
        if (grades.remove(name) != null) {
            System.out.println("Student removed: " + name);
        } else {
            System.out.println("Student not found.");
        }
    }

    public void displayGrade(String name) {
        Integer grade = grades.get(name);
        if (grade != null) {
            System.out.println(name + "'s grade: " + grade);
        } else {
            System.out.println("Student not found.");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StudentGrades sg = new StudentGrades();

        sg.addStudent("Alice", 85);
        sg.addStudent("Bob", 90);
        sg.displayGrade("Alice");
        sg.removeStudent("Bob");
        sg.displayGrade("Bob");

        sc.close();
    }
}

