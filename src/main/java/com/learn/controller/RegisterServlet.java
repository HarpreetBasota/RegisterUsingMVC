package com.learn.controller;

import java.io.IOException;

import com.learn.bean.RegisterBean;
import com.learn.service.RegisterService;
import com.learn.Util.RegisterUtil;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    private RegisterService registerService;

    @Override
    public void init() throws ServletException {
        registerService = new RegisterService();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("register.jsp").forward(request, response);
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
    	// 1. RegisterUtill reads the fields from HttpServletRequest
    	//2. if any are blank-> returns an error msg
    	//3. Servlet puts that message into request as weeorMessage and sends user back to register page
    	
        // Validating form fields
        String validationError = RegisterUtil.validateRequest(request);
        if (validationError != null) {
            request.setAttribute("errorMessage", validationError);
            request.getRequestDispatcher("register.jsp").forward(request, response);
            return;  
        }

        //  If validation passes, continue with registration
        String firstName = request.getParameter("firstName");
        String lastName  = request.getParameter("lastName");
        String username  = request.getParameter("username");
        String password  = request.getParameter("password");
        
        // Goes to resgisterBean
        RegisterBean user = new RegisterBean();
        user.setFirstName(firstName);
        user.setLastName(lastName);
        user.setUsername(username);
        user.setPassword(password);

        //calling registerService layer
        String result = registerService.register(user); 
        	// using switch to check if the user
        switch (result) {
            case "duplicate":
                request.setAttribute("errorMessage",
                    "Username already exists. Please choose a different username.");
                request.getRequestDispatcher("register.jsp").forward(request, response);
                break;

            case "success":
                request.setAttribute("message", "Registration successful! Please login.");
                request.getRequestDispatcher("login.jsp").forward(request, response);
                break;

            default:
                request.setAttribute("errorMessage",
                    "Registration failed due to a system error. Please try again.");
                request.getRequestDispatcher("register.jsp").forward(request, response);
        }
    }

}
