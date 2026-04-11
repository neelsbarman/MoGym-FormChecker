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

    public boolean checkUserExists(String name) throws SQLException {
        return dao.checkUserExists(name);
    }

    public boolean validUser(String name, String password) throws SQLException {
        return dao.validUser(name, password);
    }

    public void deleteUser(String name) throws SQLException {
        dao.delete(name);
    }

    public int getUserIdbyUsername(String username) throws SQLException {
        return dao.getUserIdByUsername(username);
    }
}
