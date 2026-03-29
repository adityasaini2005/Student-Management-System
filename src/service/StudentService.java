// Handles CRUD operations
//this is service code
//service
package service;

import model.Student;
import util.DBConnection;

import java.sql.*;

public class StudentService {

    // Add student
    public void addStudent(Student student) {
        try {
            Connection con = DBConnection.getConnection();

            String query = "INSERT INTO students VALUES (?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, student.getId());
            ps.setString(2, student.getName());
            ps.setInt(3, student.getAge());
            ps.setString(4, student.getCourse());

            ps.executeUpdate();
            System.out.println("Student added to database!");

        } catch (Exception e) {
            System.out.println("Error adding student: " + e.getMessage());
        }
    }

    // View all students
    public void viewStudents() {
        try {
            Connection con = DBConnection.getConnection();

            String query = "SELECT * FROM students";
            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(query);

            while (rs.next()) {
                System.out.println("ID: " + rs.getInt("id") +
                        ", Name: " + rs.getString("name") +
                        ", Age: " + rs.getInt("age") +
                        ", Course: " + rs.getString("course"));
            }

        } catch (Exception e) {
            System.out.println("Error fetching students: " + e.getMessage());
        }
    }

    // Search student
    public Student searchStudent(int id) {
        try {
            Connection con = DBConnection.getConnection();

            String query = "SELECT * FROM students WHERE id=?";
            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return new Student(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getInt("age"),
                        rs.getString("course")
                );
            }

        } catch (Exception e) {
            System.out.println("Error searching student: " + e.getMessage());
        }
        return null;
    }

    // Update student
    public void updateStudent(int id, String name, int age, String course) {
        try {
            Connection con = DBConnection.getConnection();

            String query = "UPDATE students SET name=?, age=?, course=? WHERE id=?";
            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, name);
            ps.setInt(2, age);
            ps.setString(3, course);
            ps.setInt(4, id);

            int rows = ps.executeUpdate();

            if (rows > 0)
                System.out.println("Student updated successfully!");
            else
                System.out.println("Student not found.");

        } catch (Exception e) {
            System.out.println("Error updating student: " + e.getMessage());
        }
    }

    // Delete student
    public void deleteStudent(int id) {
        try {
            Connection con = DBConnection.getConnection();

            String query = "DELETE FROM students WHERE id=?";
            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, id);
            ps.executeUpdate();

            System.out.println("Student deleted from database.");

        } catch (Exception e) {
            System.out.println("Error deleting student: " + e.getMessage());
        }
    }
}