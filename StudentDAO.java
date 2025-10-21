package ro.emanuel.student.dao;

import java.sql.*;
import java.util.ArrayList;

import ro.emanuel.student.helper.DBHelper;
import ro.emanuel.student.pojo.Student.Student;

public class StudentDAO {

    public static ArrayList<Student> getAll() throws SQLException {
        Connection conn = DBHelper.getConnection();
        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery("SELECT * FROM tb_ooptema");

        ArrayList<Student> result = new ArrayList<>();

        while (rs.next()) {
            int id = rs.getInt("id");
            String name = rs.getString("Student");
            String city = rs.getString("oras");
            int grade = rs.getInt("nota");
            Student s = new Student(id, name, city, grade);
            result.add(s);
        }

        DBHelper.closeConnection();
        return result;
    }

    public static void createStudent(Student s) throws SQLException {
        Connection conn = DBHelper.getConnection();
        String query = "INSERT INTO tb_ooptema (Student, oras, nota) VALUES (?, ?, ?)";
        PreparedStatement ps = conn.prepareStatement(query);

        ps.setString(1, s.getName());
        ps.setString(2, s.getCity());
        ps.setInt(3, s.getGrade());

        ps.executeUpdate();
        DBHelper.closeConnection();
    }

    public static boolean deleteStudent(int id) throws SQLException {
        Connection conn = DBHelper.getConnection();
        Statement stmt = conn.createStatement();
        int affectedRows = stmt.executeUpdate("DELETE FROM tb_ooptema WHERE id = " + id);
        DBHelper.closeConnection();
        return affectedRows > 0;
    }

    public static void updateStudent(Student s) throws SQLException {
        Connection conn = DBHelper.getConnection();
        String query = "UPDATE tb_ooptema SET Student=?, oras=?, nota=? WHERE id=?";
        PreparedStatement ps = conn.prepareStatement(query);
        ps.setString(1, s.getName());
        ps.setString(2, s.getCity());
        ps.setInt(3, s.getGrade());
        ps.setInt(4, s.getId());
        ps.executeUpdate();
        DBHelper.closeConnection();
    }
}
