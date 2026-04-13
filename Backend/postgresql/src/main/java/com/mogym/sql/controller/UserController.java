package com.mogym.sql.controller;

import com.mogym.sql.model.Users;
import org.springframework.web.bind.annotation.*;
import java.sql.*;
import jakarta.servlet.http.HttpSession;
import com.mogym.sql.service.UserService;

@RestController
@RequestMapping("/users")
public class UserController {
    private final UserService service = new UserService();

    @PostMapping("/entry")
    public void register(@RequestBody Users entry) throws SQLException {
        if(!service.checkUserExists(entry.getUsername())) {
            service.addUser(entry.getUsername(), entry.getPassword(), entry.getDob());
        } else {
            throw new RuntimeException("User already exists");
        }
    }   

    @PostMapping("/login")
    public boolean login(@RequestBody Users entry, HttpSession session) throws SQLException {
        if(service.validUser(entry.getUsername(), entry.getPassword())) {
            session.setAttribute("username", entry.getUsername());
            return true;
        } else {
            return false;
        }
    }

    @DeleteMapping("/deleteUser")
    public void deleteUser(HttpSession session) throws SQLException {
        String username = (String) session.getAttribute("username");
        service.deleteUser(username);
    }

    @PostMapping("/logout")
    public void logout(HttpSession session) {
        session.invalidate();
    }
}
