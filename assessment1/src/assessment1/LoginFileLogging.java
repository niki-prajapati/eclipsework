package assessment1;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class LoginFileLogging {
	private static final String VALID_USERNAME = "admin";
    private static final String VALID_PASSWORD = "12345";

    
    public static void login(String username, String password) {
        String status;
        if(username.equals(VALID_USERNAME) && password.equals(VALID_PASSWORD)) {
            status = "Pass - Login Successful";
        } else {
            status = "Fail - Access Denied";
        }

        
        logResult(username, status);
    }
    private static void logResult(String username, String status) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("results.txt", true))) {
            LocalDateTime now = LocalDateTime.now();
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

            writer.write("[" + now.format(formatter) + "] User: " + username + " → " + status);
            writer.newLine();
        } catch (IOException e) {
            System.out.println("Error writing to file: " + e.getMessage());
        }
    }

    
    public static void main(String[] args) {
        login("admin", "12345");       
        login("user1", "wrongpass");   
        login("guest", "guest123");    
    }


}
