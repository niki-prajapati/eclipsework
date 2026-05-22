package assessment1;


class InvalidLoginException extends Exception {
    public InvalidLoginException(String message) {
        super(message);
    }
}
public class LoginWithException {
	
	 private static final String VALID_USERNAME = "admin";
	    private static final String VALID_PASSWORD = "12345";

	    // Login method with exception handling
	    public static void login(String username, String password) throws InvalidLoginException {
	        if(username.equals(VALID_USERNAME) && password.equals(VALID_PASSWORD)) {
	            System.out.println("Login Successful");
	        } else {
	            // Throw custom exception if login fails
	            throw new InvalidLoginException("Invalid credentials for user: " + username);
	        }
	    }
	    public static void main(String[] args) {
	        try {
	            // Attempt login with wrong credentials
	            login("user1", "wrongpass");
	        } catch (InvalidLoginException e) {
	            // Handle exception gracefully
	            System.out.println("Access Denied → " + e.getMessage());
	        }

	        try {
	            // Attempt login with correct credentials
	            login("admin", "12345");
	        } catch (InvalidLoginException e) {
	            System.out.println("Access Denied → " + e.getMessage());
	        }
	    }
	}

}
