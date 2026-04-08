package com.mogym.sql.controller;

import com.mogym.sql.model.Users;
import org.springframework.web.bind.annotation.*;
import java.sql.*;
import com.mogym.sql.service.UserService;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/users")
public class UserController {
    private final UserService service = new UserService();
    @PostMapping("/{username}/entry")
    public void addUser(@PathVariable String username, @RequestBody Users entry) throws SQLException {
        service.addUser( username, entry.getPassword(), entry.getDob());
    }

    public void deleteUser(@PathVariable String username) throws SQLException {
        service.deleteUser(username);
    }
}
