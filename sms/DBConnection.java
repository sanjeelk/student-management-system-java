package sms;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    public static Connection connect() {

        Connection conn = null;

        try {

            conn = DriverManager.getConnection(
                    "jdbc:sqlite:C:/Users/Lenovo/IdeaProjects/StudentManagementSystem1/studentdb.db"
            );

            System.out.println("Database Connected Successfully");

        } catch (Exception e) {

            System.out.println(e);

        }

        return conn;
    }
}