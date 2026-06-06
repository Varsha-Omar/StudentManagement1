package org.example;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class RegisterStudent {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Email: ");
        String email = sc.nextLine();

        System.out.print("Enter Password: ");
        String password = sc.nextLine();

        System.out.print("Enter Course: ");
        String course = sc.nextLine();

        System.out.print("Enter Mobile: ");
        String mobile = sc.nextLine();

        try {

            Connection con = DBConnection.getConnection();

            String query = "INSERT INTO students(name,email,password,course,mobile) VALUES(?,?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, name);
            ps.setString(2, email);
            ps.setString(3, password);
            ps.setString(4, course);
            ps.setString(5, mobile);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Student Registered Successfully");
            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}