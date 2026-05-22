package com.smartparking;
import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    static Connection connect() {

        Connection con = null;

        try {

            // Load JDBC Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Database Connection
            con = DriverManager.getConnection(
                    "jdbc:mysql://127.0.0.1:3306/smart_parking",
                    "root",
                    "root123"
            );

            System.out.println("Database Connected");

        } catch (Exception e) {

            System.out.println(e);

        }

        return con;
    }
}

