package com.eg.UserRegistration;

import com.eg.UserRegistration.exception.InvalidUserDetailException;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.Scanner;

@SpringBootApplication
public class UserRegistrationApplication {

	private String firstName;
	private String lastName;
	private String email;
	private String password;

	// Setters
	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public void setEmail(String email) {
		this.email = email;
	}
	public void setPassword(String password){
		this.password = password;
	}

	// Getters
	public String getFirstName() {
		return firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public String getEmail() {
		return email;
	}

	public String getPassword() {
		return password;
	}


	public static void main(String[] args) throws InvalidUserDetailException {

		SpringApplication.run(UserRegistrationApplication.class, args);

		Scanner scanner = new Scanner(System.in);

		UserRegistrationApplication user = new UserRegistrationApplication();

		System.out.print("Enter first name: ");
		String firstName = scanner.next();

		System.out.print("Enter last name: ");
		String lastName = scanner.next();

		System.out.print("Enter email id: ");
		String email = scanner.next();

		scanner.nextLine();

		System.out.print("Enter valid mobile number with country code: ");
		String mobileNumber = scanner.nextLine();

		System.out.print("Enter password: ");
		String password = scanner.next();

		boolean validName = UserValidator.isValidName(firstName) && UserValidator.isValidName(lastName);
		boolean validEmail = UserValidator.isValidEmail(email);
		boolean validMobile = UserValidator.isValidMobile(mobileNumber);
		boolean validPassword = UserValidator.isValidPassword(password);

		if (validName) {
			user.setFirstName(firstName);
			user.setLastName(lastName);
			System.out.println("\nValid first name: " + user.getFirstName() +
					"\nValid last name: " + user.getLastName());
		} else {
			System.out.println("First name & Last name must start with a capital letter and have at least 3 characters.");
		}

		if (validEmail) {
			user.setEmail(email);
			System.out.println("Valid email: " + user.getEmail());
		} else {
			System.out.println("Invalid email format. Example: abc.xyz@bl.co.in");
		}

		if (validMobile) {
			System.out.println("Valid mobile number.");
		} else {
			System.out.println("Invalid mobile number. Expected format: +91 9876543210");
		}

		if (validPassword) {
			System.out.println("Password is valid ");
		} else {
			System.out.println("Password is invalid.");
			System.out.println("Rules:");
			System.out.println("- Minimum 8 characters");
			System.out.println("- At least 1 uppercase letter");
		}
		scanner.close();

		try {
			System.out.println(UserValidatorLambda.validateFirstName.validate("John"));
			System.out.println(UserValidatorLambda.validateLastName.validate("Smith"));
			System.out.println(UserValidatorLambda.validateEmail.validate("abc.xyz@bl.co.in"));
			System.out.println(UserValidatorLambda.validateMobile.validate("91 9876543210"));
			System.out.println(UserValidatorLambda.validatePassword.validate("Abc@1234"));

			// Sad case - should throw Exception
			System.out.println(UserValidatorLambda.validateFirstName.validate("jo"));
		} catch (InvalidUserDetailException e) {
			System.out.println(e.getMessage());
		}

	}

}
