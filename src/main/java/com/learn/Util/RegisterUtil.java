package com.learn.Util;

import jakarta.servlet.http.HttpServletRequest;

public class RegisterUtil {

    public static String validateRequest(HttpServletRequest request) {

        String firstName = request.getParameter("firstName");
        String lastName  = request.getParameter("lastName");
        String username  = request.getParameter("username");
        String password  = request.getParameter("password");

        if (firstName == null || firstName.isBlank() ||
            lastName == null  || lastName.isBlank()  ||
            username == null  || username.isBlank()  ||
            password == null  || password.isBlank()) {

            return "All fields (first name, last name, username, password) are required.";
        }

        return null; 
    }
}
