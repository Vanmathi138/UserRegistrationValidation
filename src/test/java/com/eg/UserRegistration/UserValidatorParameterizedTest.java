package com.eg.UserRegistration;
import com.eg.UserRegistration.exception.InvalidUserDetailException;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import static org.junit.jupiter.api.Assertions.*;

public class UserValidatorParameterizedTest {

    @ParameterizedTest
    @ValueSource(strings = {
            "abc.xyz@bl.co.in",  //valid
            "abc@bl.co",
            "abc-100@bl.net",
            "abc.100@bl.com.au",
            "abc@bl.in",
            "abc",               // invalid
            "abc@.com.my",
            "abc123@gmail.a",
            "abc123@.com",
            "abc123@.com.com",
            ".abc@abc.com",
            "abc()*@gmail.com"
    })
    void validateEmailTest(String email) {
        try {
            boolean result = UserValidator.isValidEmail(email);
            System.out.println(" Valid Email: " + email);
            assertTrue(result); // Happy Case
        } catch (InvalidUserDetailException e) {
            System.out.println( e.getMessage());
            assertTrue(e.getMessage().contains("Invalid Email")); // Sad Case
        }
    }
}

