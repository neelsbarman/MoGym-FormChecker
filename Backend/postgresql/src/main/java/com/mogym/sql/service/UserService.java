package com.mogym.sql.service;

import com.mogym.sql.DAO.UserDAO;
import com.mogym.sql.model.Users;
import java.sql.SQLException;
import java.time.LocalDate;

public class UserService {
    private UserDAO dao = new UserDAO();

    public void addUser(String name, String password, LocalDate dob) throws SQLException {
        Users user = new Users();
        user.setUsername(name);
        user.setPassword(password);
        user.setDob(dob);
        dao.insert(user);
    }

    public void displayUsers() throws SQLException {
        for (Users user : dao.getAll()) {
            System.out.println(user.getUsername() + " - " + user.getDob());
        }
    }

    public void deleteUser(String name) throws SQLException {
        dao.delete(name);
    }
}
