package demo_jdbc;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.Scanner;

public class DBOperation {

    public static void insertStudent(Scanner sc) {
        try {
            Connection con = DBConnection.getConnection();

            System.out.println("Enter student name:");
            String name = sc.nextLine();
            System.out.println("Enter city:");
            String city = sc.nextLine();

            String insertQuery = "INSERT INTO student(name, city) VALUES (?, ?)";
            PreparedStatement pstmt = con.prepareStatement(insertQuery);
            pstmt.setString(1, name);
            pstmt.setString(2, city);

            int rowsInserted = pstmt.executeUpdate();
            System.out.println(rowsInserted + " record(s) inserted successfully.");

            pstmt.close();
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void viewAllStudent() {
        try {
            Connection con = DBConnection.getConnection();
            String selectQuery = "SELECT * FROM student";
            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery(selectQuery);

            while (rs.next()) {
                int id = rs.getInt("id");
                String name = rs.getString("name");
                String city = rs.getString("city");

                System.out.printf("ID: %d | Name: %s | City: %s\n", id, name, city);
            }

            rs.close();
            stmt.close();
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void updateStudent(Scanner sc) {
        try {
            Connection con = DBConnection.getConnection();

            System.out.println("Enter student ID to update:");
            int id = sc.nextInt();
            sc.nextLine();  // consume the leftover newline

            String checkQuery = "SELECT * FROM student WHERE id=?";
            PreparedStatement checkPstmt = con.prepareStatement(checkQuery);
            checkPstmt.setInt(1, id);
            ResultSet rs = checkPstmt.executeQuery();

            if (rs.next()) {
                System.out.println("Enter new name:");
                String newName = sc.nextLine();
                System.out.println("Enter new city:");
                String newCity = sc.nextLine();

                String updateQuery = "UPDATE student SET name=?, city=? WHERE id=?";
                PreparedStatement updatePstmt = con.prepareStatement(updateQuery);
                updatePstmt.setString(1, newName);
                updatePstmt.setString(2, newCity);
                updatePstmt.setInt(3, id);

                int rowsUpdated = updatePstmt.executeUpdate();
                System.out.println(rowsUpdated + " record(s) updated successfully.");

                updatePstmt.close();
            } else {
                System.out.println("Student with ID " + id + " not found.");
            }

            rs.close();
            checkPstmt.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void deleteStudent(Scanner sc) {
        try {
            Connection con = DBConnection.getConnection();

            System.out.println("Enter student ID to delete:");
            int id = sc.nextInt();
            sc.nextLine();  // consume leftover newline

            String checkQuery = "SELECT * FROM student WHERE id=?";
            PreparedStatement checkPstmt = con.prepareStatement(checkQuery);
            checkPstmt.setInt(1, id);
            ResultSet rs = checkPstmt.executeQuery();

            if (rs.next()) {
                String deleteQuery = "DELETE FROM student WHERE id=?";
                PreparedStatement deletePstmt = con.prepareStatement(deleteQuery);
                deletePstmt.setInt(1, id);

                int rowsDeleted = deletePstmt.executeUpdate();
                System.out.println(rowsDeleted + " record(s) deleted successfully.");

                deletePstmt.close();
            } else {
                System.out.println("Student with ID " + id + " not found.");
            }

            rs.close();
            checkPstmt.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
