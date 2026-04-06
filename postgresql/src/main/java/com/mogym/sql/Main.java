package com.mogym.sql;

import com.mogym.sql.Service.UserService;  
import java.time.LocalDate;
import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {
        UserService userService = new UserService();
        userService.addUser("Susan", "helo123", LocalDate.parse("2001-01-01"));
        userService.displayUsers();
    }
}