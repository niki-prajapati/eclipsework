package assessment1;


public class overloading {

	
	public void login(String username, String password) {
        if(username.equals("admin") && password.equals("12345")) {
            System.out.println("Login Successful with Username & Password");
        } else {
            System.out.println("Access Denied (Username & Password)");
        }
    }

    
    public void login(String username, String password, int otp) {
        if(username.equals("admin") && password.equals("12345") && otp == 9999) {
            System.out.println("Login Successful with Username, Password & OTP");
        } else {
            System.out.println("Access Denied (Username, Password & OTP)");
        }
    }

    
    public void login(long phoneNumber, String password) {
        if(phoneNumber == 9876543210L && password.equals("pass123")) {
            System.out.println("Login Successful with Phone Number & Password");
        } else {
            System.out.println("Access Denied (Phone Number & Password)");
        }
    }
    public static void main(String[] args) {
        overloading obj = new overloading();

        
        obj.login("admin", "12345");                  
        obj.login("admin", "12345", 9999);            
        obj.login(9876543210L, "pass123");            
    }
}

