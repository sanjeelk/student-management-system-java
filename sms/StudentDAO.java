package sms;

import java.sql.Connection;
import java.sql.Statement;

public class StudentDAO {

    public void createTable() {

        try {

            Connection conn = DBConnection.connect();

            String sql =
                    "CREATE TABLE IF NOT EXISTS students (" +
                            "id INTEGER PRIMARY KEY, " +
                            "name TEXT, " +
                            "age INTEGER, " +
                            "course TEXT)";

            Statement stmt = conn.createStatement();

            stmt.execute(sql);

            System.out.println("Table Created Successfully");

        } catch (Exception e) {

            System.out.println(e);

        }
    }

    public void addStudent(Student s) {

        try {

            Connection conn = DBConnection.connect();

            String sql =
                    "INSERT INTO students(id,name,age,course) VALUES(?,?,?,?)";

            var ps = conn.prepareStatement(sql);

            ps.setInt(1, s.id);
            ps.setString(2, s.name);
            ps.setInt(3, s.age);
            ps.setString(4, s.course);

            ps.executeUpdate();

            System.out.println("Student Added Successfully");

        } catch (Exception e) {

            System.out.println(e);

        }
    }

    public void viewStudents() {

        try {

            Connection conn = DBConnection.connect();

            String sql = "SELECT * FROM students";

            var stmt = conn.createStatement();

            var rs = stmt.executeQuery(sql);

            while (rs.next()) {

                System.out.println(
                        rs.getInt("id") + " "
                                + rs.getString("name") + " "
                                + rs.getInt("age") + " "
                                + rs.getString("course")
                );

            }

        } catch (Exception e) {

            System.out.println(e);

        }
    }

    public void updateStudent(int id, String newName) {

        try {

            Connection conn = DBConnection.connect();

            String sql =
                    "UPDATE students SET name = ? WHERE id = ?";

            var ps = conn.prepareStatement(sql);

            ps.setString(1, newName);
            ps.setInt(2, id);

            ps.executeUpdate();

            System.out.println("Student Updated Successfully");

        } catch (Exception e) {

            System.out.println(e);

        }
    }

    public void deleteStudent(int id) {

        try {

            Connection conn = DBConnection.connect();

            String sql =
                    "DELETE FROM students WHERE id = ?";

            var ps = conn.prepareStatement(sql);

            ps.setInt(1, id);

            ps.executeUpdate();

            System.out.println("Student Deleted Successfully");

        } catch (Exception e) {

            System.out.println(e);

        }
    }

}