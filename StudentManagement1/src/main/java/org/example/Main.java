package org.example;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
            System.out.println("1. Register Student");
            System.out.println("2. View Students");
            System.out.println("3. Update Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    RegisterStudent.main(null);
                    break;

                case 2:
                    ViewStudent.main(null);
                    break;

                case 3:
                    UpdateStudent.main(null);
                    break;

                case 4:
                    DeleteStudent.main(null);
                    break;

                case 5:
                    System.out.println("Bye 👋");
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }
}