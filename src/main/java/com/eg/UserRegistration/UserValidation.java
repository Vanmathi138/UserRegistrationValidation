package com.eg.UserRegistration;

import com.eg.UserRegistration.exception.InvalidUserDetailException;
@FunctionalInterface
public interface UserValidation {
    boolean validate(String input) throws InvalidUserDetailException;
}
