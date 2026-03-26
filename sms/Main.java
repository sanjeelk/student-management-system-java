package sms;

public class Main {

    public static void main(String[] args) {

        StudentDAO dao = new StudentDAO();

        dao.createTable();

        // Add Student
        Student s1 =
                new Student(2, "Amit", 21, "BCA");

        dao.addStudent(s1);

        // View Students
        dao.viewStudents();

        // Update Student
        dao.updateStudent(2, "Amit Kumar");

        // View again
        dao.viewStudents();

        // Delete Student
        dao.deleteStudent(2);

        // Final View
        dao.viewStudents();

    }
}