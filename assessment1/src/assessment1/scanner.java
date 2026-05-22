package assessment1;

import java.util.Scanner;

public class scanner {
	public static void main(String[] args) {
		 Scanner sc = new Scanner(System.in);

	        // Hardcoded valid credentials
	        String validUsername = "admin";
	        String validPassword = "12345";

	        // Accept user input
	        System.out.print("Enter Username: ");
	        String username = sc.nextLine();

	        System.out.print("Enter Password: ");
	        String password = sc.nextLine();

	        // Compare inputs with valid credentials
	        if(username.equals(validUsername) && password.equals(validPassword)) {
	            System.out.println("Login Successful");
	        } else {
	            System.out.println("Access Denied");
	        }

	        sc.close();
	    }
	
	}


