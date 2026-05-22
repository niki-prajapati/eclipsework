package assessment1;

import java.util.HashMap;
import java.util.Map;

public class multiuser {
	public static void main(String[] args) {
        // Store multiple sets of credentials
        HashMap<String, String> credentials = new HashMap<>();
        credentials.put("admin", "12345");
        credentials.put("user1", "pass1");
        credentials.put("user2", "pass2");

        // Simulate login attempts
        for (Map.Entry<String, String> entry : credentials.entrySet()) {
            String username = entry.getKey();
            String password = entry.getValue();

            // Hardcoded valid check (for demo, assume only admin is valid)
            if(username.equals("admin") && password.equals("12345")) {
                System.out.println("Login Successful for: " + username);
            } else {
                System.out.println("Access Denied for: " + username);
            }
        }
    }
}
