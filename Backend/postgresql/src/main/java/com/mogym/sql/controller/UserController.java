package com.mogym.sql.controller;

import com.mogym.sql.model.Users;
import org.springframework.web.bind.annotation.*;
import java.sql.*;
import com.mogym.sql.service.UserService;


@RestController
@RequestMapping("/users")
public class UserController {
    private final UserService service = new UserService();
    @PostMapping("/{usrname}/entry")
    public void addUser(@PathVariable String usrname, @RequestBody Users entry) throws SQLException {
        service.addUser( usrname, entry.getPassword(), entry.getDob());
            }

    public void deleteUser(@PathVariable String usrname) throws SQLException {
        service.deleteUser(usrname);
    }
}
