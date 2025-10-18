package io.github.youknowme;

import java.sql.*;

public class DatabaseConnector {

    private static final String URL = "jdbc:mysql://localhost:3306/attendance_db";
    private static final String User = "root";
    private static final String Password = "2310992371@As";


    public static Connection getConnection() throws SQLException{
        return DriverManager.getConnection(URL, User , Password);
    }


    public static void initializeDatabase(){

        String createTable = "CREATE TABLE IF NOT EXISTS attendance_records ("
                + "id INT AUTO_INCREMENT PRIMARY KEY, "
                + "student_name VARCHAR(100) NOT NULL, "
                + "subject VARCHAR(100) NOT NULL, "
                + "lecture_date DATE NOT NULL, "
                + "status ENUM('Present', 'Absent') NOT NULL" // More efficient than VARCHAR
                + ")";


        try(
            Connection conn = getConnection();
            Statement stmt = conn.createStatement();
        ){
            stmt.execute(createTable);
            System.out.println("Database Initialized.");
            }
         catch (SQLException e) {
            System.err.print("Database initialization failed!" + e.getMessage());
        }

    }




}
