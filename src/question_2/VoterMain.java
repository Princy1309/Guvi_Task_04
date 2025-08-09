package question_2;

import java.util.Scanner;

public class VoterMain {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter Voter ID: ");
            int id = sc.nextInt();
            sc.nextLine(); // consume newline

            System.out.print("Enter Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Age: ");
            int age = sc.nextInt();

            Voter v = new Voter(id, name, age);
            System.out.println("Voter registered successfully: " + v);

        } catch (InvalidVoterAgeException e) {
            System.out.println("Error: " + e.getMessage());
        }

        sc.close();
    }
}
