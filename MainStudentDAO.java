package ro.emanuel.student.MainStudentDAO;

import java.sql.SQLException;
import java.util.ArrayList;

import ro.emanuel.student.dao.StudentDAO;
import ro.emanuel.student.pojo.Student.Student;

public class MainStudentDAO {

    public static void main(String[] args) throws SQLException {

        // ✅ Citire din DB
        ArrayList<Student> students = StudentDAO.getAll();
        for (Student s : students) {
            System.out.println(s.getId() + ": " + s.getName() + " - " + s.getCity() + " - " + s.getGrade());
        }

        // ✅ Inserare
        Student newStudent = new Student("Patrick", "Oradea", 10);
        StudentDAO.createStudent(newStudent);

        // ✅ Ștergere
        boolean deleted = StudentDAO.deleteStudent(4);
        System.out.println(deleted ? "Student deleted!" : "Student not deleted!");

        // ✅ Update
        Student updated = new Student(2, "Patrick", "Pucioasa", 8);
        StudentDAO.updateStudent(updated);
    }
}
