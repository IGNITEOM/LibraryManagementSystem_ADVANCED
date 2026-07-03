package com.library.dao;

import com.library.model.User;
import com.library.util.DatabaseConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class UserDAO {

    private final Connection connection;

    public UserDAO() {

        connection = DatabaseConnection
                .getInstance()
                .getConnection();
    }

    public User authenticate(
            String username,
            String password) {

        if (connection == null) {
            return null;
        }

        String sql = """
                SELECT *
                FROM users
                WHERE username = ?
                AND password = ?
                """;

        try (PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setString(
                    1,
                    username
            );

            statement.setString(
                    2,
                    password
            );

            try (ResultSet resultSet =
                         statement.executeQuery()) {

                if (resultSet.next()) {

                    return new User(
                            resultSet.getInt("id"),
                            resultSet.getString(
                                    "username"
                            ),
                            resultSet.getString(
                                    "password"
                            ),
                            resultSet.getString(
                                    "role"
                            )
                    );
                }
            }

        } catch (Exception exception) {

            System.out.println(
                    "Authentication error: "
                            + exception.getMessage()
            );
        }

        return null;
    }
}