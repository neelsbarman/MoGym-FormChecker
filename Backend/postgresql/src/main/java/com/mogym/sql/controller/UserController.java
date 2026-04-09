package com.mogym.sql.controller;

import com.mogym.sql.model.Users;
import org.springframework.web.bind.annotation.*;
import java.sql.*;
import jakarta.servlet.http.HttpSession;
import com.mogym.sql.service.UserService;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/users")
public class UserController {
    private final UserService service = new UserService();

    @PostMapping("/entry")
    public void register(@PathVariable String username, @RequestBody Users entry) throws SQLException {
        if(!service.checkUserExists(username)) {
            service.addUser(username, entry.getPassword(), entry.getDob()); 
        } else {
            throw new RuntimeException("User already exists");
        }
    }   

    @PostMapping("/login")
    public boolean login(@PathVariable String username, @RequestBody Users entry, HttpSession session) throws SQLException {
        if(service.validUser(username, entry.getPassword())) {
            session.setAttribute("username", username);
            return true;
        } else {
            return false;
        }
    }

    @DeleteMapping("/{username}")
    public void deleteUser(@PathVariable String username) throws SQLException {
        service.deleteUser(username);
    }
}
