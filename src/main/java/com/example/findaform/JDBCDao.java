package com.example.findaform;

import java.sql.*;

public class JDBCDao {
    private static final String DATABASE_URL = "jdbc:mysql://localhost:3306/findformsschema?useSSL=false";
    private static final String DATABASE_USERNAME = "root";
    private static final String DATABASE_PASSWORD = "root";
    private static final String INSERT_QUERY = "INSERT INTO find_registration_form(student_id, full_name, student_shop, student_height, student_weight) VALUES (?, ?, ?)";

    public void insertRecord(String student, String studentFullName, String studentShop, String studentHeight, String studentWeight) throws SQLException {
        try (Connection connection = DriverManager.getConnection(DATABASE_URL, DATABASE_USERNAME, DATABASE_PASSWORD); PreparedStatement preparedStatement = connection.prepareStatement(INSERT_QUERY)) {
            preparedStatement.setString(1, student);
            preparedStatement.setString(2, studentFullName);
            preparedStatement.setString(3, studentShop);
            preparedStatement.setString(4, studentHeight);
            preparedStatement.setString(5, studentWeight);

            System.out.println(preparedStatement);

            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            printSQLException(e);
        }
    }

    public static void retrieveRecords() throws Exception {
        Connection connection = DriverManager.getConnection(DATABASE_URL, DATABASE_USERNAME, DATABASE_PASSWORD);
        Statement statement = connection.createStatement();
        ResultSet resultSet = statement.executeQuery("SELECT * FROM find_registration_form");

        System.out.println("Records in the database:");
        while (resultSet.next()) {
            int id_registration_form = resultSet.getInt("id_registration_form");
            String student_id = resultSet.getString("student_id");
            String full_name = resultSet.getString("full_name");
            String student_shop = resultSet.getString("student_shop");
            String student_height = resultSet.getString("student_height");
            String student_weight = resultSet.getString("student_weight");

            System.out.println("ID: " + id_registration_form + " | ID: " + student_id + " | Full Name: " + full_name + " | Shop: " + student_shop + " | Height: " + student_height + " | Weight: " + student_weight);
        }
    }

    public static void printSQLException(SQLException ex) {
        for (Throwable e: ex) {
            if (e instanceof SQLException) {
                e.printStackTrace(System.err);
                System.err.println("SQLState: " + ((SQLException) e).getSQLState());
                System.err.println("Error Code: " + ((SQLException) e).getErrorCode());
                System.err.println("Message: " + e.getMessage());

                Throwable t = ex.getCause();
                while (t != null) {
                    System.out.println("Cause: " + t);
                    t = t.getCause();
                }
            }
        }
    }
}
