package com.learn.service;

import com.learn.bean.RegisterBean;
import com.learn.dao.RegisterDAO;

public class RegisterService {

    private RegisterDAO registerDAO;

    public RegisterService() {
        this.registerDAO = new RegisterDAO();
    }
    //1. Ask DAO if the username already exists
    //2. if yes-> returns "Dublicate
    //3. if not-> tries to insert new user in Data Base
    //4. if insert works->print success, if DB error then error
    
    public String register(RegisterBean user) {

        // check if username already exists
        boolean exists = registerDAO.userExists(user.getUsername());
        if (exists) {
            return "duplicate";
        }

        boolean inserted = registerDAO.registerUser(user);
        if (inserted) {
            return "success";
        } else {
            return "error";
        }
    }

    public RegisterBean login(String username, String password) {
        return registerDAO.validateUser(username, password);
    }
}
