package com.eg.UserRegistration;

import com.eg.UserRegistration.exception.InvalidUserDetailException;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class UserRegistrationApplicationTests {

	//first name
	@Test
	void properFirstName() {
		assertTrue(UserValidator.isValidName("John"));
	}

	@Test
	void wrongFirstName() {
		assertFalse(UserValidator.isValidName("Jo"));
	}

	//last name
	@Test
	void properLastName() {
		assertTrue(UserValidator.isValidName("Smith"));
	}

	@Test
	void wrongLastName() {
		assertFalse(UserValidator.isValidName("sm"));
	}

//email
	@Test
	void validEmail() throws InvalidUserDetailException {
		assertTrue(UserValidator.isValidEmail("abc.xyz@bl.co.in"));
	}

	@Test
	void invalidEmail() throws InvalidUserDetailException{
		assertFalse(UserValidator.isValidEmail("abc@.in"));
	}

	// mobile
	@Test
	void properMobileNum() {
		assertTrue(UserValidator.isValidMobile("91 9876543210"));
	}

	@Test
	void invalidMoBileNum() {
		assertFalse(UserValidator.isValidMobile("876543210"));
	}

//password
	@Test
	void validPassword() {
		assertTrue(UserValidator.isValidPassword("Abc@1234"));
	}

	@Test
	void invalidPassword() {
		assertFalse(UserValidator.isValidPassword("Abc12345"));
	}
}
