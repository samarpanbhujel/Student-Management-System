package com.student;

import java.sql.*;

public class JdbcUtill {
    static {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    public static Connection getConnection() throws SQLException {
        Connection connect =DriverManager.getConnection("jdbc:mysql://localhost:3306/student_management_system","root","");
        return connect;
    }

    public static Statement getStatement(Connection connect) throws SQLException {
        return connect.createStatement();
    }

    public static void closeResources(Statement statement,Connection connect) throws SQLException{
        statement.close();
        connect.close();
    }
}