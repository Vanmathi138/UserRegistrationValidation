package com.eg.UserRegistration;

import com.eg.UserRegistration.exception.InvalidUserDetailException;


public class UserValidator {

    public static boolean isValidName(String name) {
        return name.matches("^[A-Z][a-zA-Z]{2,}$");
    }

    public static boolean isValidEmail(String email) throws InvalidUserDetailException {
        String regex ="^[a-zA-Z0-9]+([._+-][a-zA-Z0-9]+)*@[a-zA-Z0-9]+(\\.[a-zA-Z]{2,}){1,2}$";
        if(email.matches(regex)){
            return true;
        }else {
            throw new InvalidUserDetailException("Invalid email: "+email);
        }
    }

    public static boolean isValidMobile(String mobile) {
        return mobile.matches("^[0-9]{1,3} [0-9]{10}$");
    }

    public static boolean isValidPassword(String password) {
        return password.matches("^(?=.*[A-Z])(?=.*[a-z])(?=.*[0-9])(?=.*[@#$%^&+=!]).{8,}$");
    }
}
