package com.eg.UserRegistration;

import com.eg.UserRegistration.exception.InvalidUserDetailException;

public class UserValidatorLambda {
    public static UserValidation validateFirstName = (firstName) -> {
        if (firstName.matches("^[A-Z][a-zA-Z]{2,}$")) {
            return true;
        } else {
            throw new InvalidUserDetailException("Invalid First Name: " + firstName);
        }
    };

    public static UserValidation validateLastName = (lastName) -> {
        if (lastName.matches("^[A-Z][a-zA-Z]{2,}$")) {
            return true;
        } else {
            throw new InvalidUserDetailException("Invalid Last Name: " + lastName);
        }
    };

    public static UserValidation validateEmail = (email) -> {
        if (email.matches("^[a-zA-Z0-9]+([._+-][a-zA-Z0-9]+)*@[a-zA-Z0-9]+(\\.[a-zA-Z]{2,}){1,2}$")) {
            return true;
        } else {
            throw new InvalidUserDetailException("Invalid Email: " + email);
        }
    };

    public static UserValidation validateMobile = (mobile) -> {
        if (mobile.matches("^[0-9]{1,3} [0-9]{10}$")) {
            return true;
        } else {
            throw new InvalidUserDetailException("Invalid Mobile: " + mobile);
        }
    };

    public static UserValidation validatePassword = (password) -> {
        if (password.matches("^(?=.*[A-Z])(?=.*[a-z])(?=.*[0-9])(?=.*[@#$%^&+=!]).{8,}$")) {
            return true;
        } else {
            throw new InvalidUserDetailException("Invalid Password: " + password);
        }
    };
}

