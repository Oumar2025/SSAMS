package com.ssams.service;

import com.ssams.database.DatabaseManager;
import com.ssams.model.User;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class UserService {

    public User login(String email, String password) {

        User user = null;

        String sql = "SELECT * FROM users WHERE email=? AND password=?";

        try {

            Connection connection = DatabaseManager.getConnection();

            PreparedStatement statement =
                    connection.prepareStatement(sql);

            statement.setString(1, email);
            statement.setString(2, password);

            ResultSet result = statement.executeQuery();

            if(result.next()) {

                user = new User();

                user.setId(result.getInt("id"));
                user.setName(result.getString("name"));
                user.setEmail(result.getString("email"));
                user.setPassword(result.getString("password"));
                user.setRole(result.getString("role"));
            }

            result.close();
            statement.close();
            DatabaseManager.closeConnection(connection);

        }

        catch(Exception e) {

            e.printStackTrace();

        }

        return user;

    }

}