package com.mogym.sql;

import java.time.LocalDate;
import java.util.*;

import com.mogym.sql.service.UserService;

public class Main {
    public static void main(String[] args) throws Exception {
        UserService userService = new UserService();
        
        userService.displayUsers();
    }
}