package javaoopsprojects;
class Registration {

    private String email;
    private String userName;
    private String password;

    public void setEmail(String email) {
        if (email.contains("yahoo")) {
            this.email = email;
            System.out.println("✓ Email set successfully: " + email);
        } else {
            System.out.println("✗ Error: Email must be a Yahoo email!");
        }
    }
    public void setUserName(String userName) {
        if (userName.isEmpty()) {
            System.out.println("✗ Error: Username cannot be empty!");
            return;
        }

        if (userName.length() <= 6) {
            System.out.println("✗ Error: Username must be longer than 6 characters!");
            return;
        }
        this.userName = userName;
        System.out.println("✓ Username set successfully: " + userName);
    }

    public void setPassword(String password) {
        if (password.isEmpty()) {
            System.out.println("✗ Error: Password cannot be empty!");
            return;
        }

        if (password.length() <= 6) {
            System.out.println("✗ Error: Password must be longer than 6 characters!");
            return;
        }

        if (userName != null && password.contains(userName)) {
            System.out.println("✗ Error: Password cannot contain username!");
            return;
        }

        this.password = password;
        System.out.println("✓ Password set successfully!");
    }

    public String getEmail() {
        return email;
    }

    public String getUserName() {
        return userName;
    }

    public void displayInfo() {
        System.out.println("REGISTRATION INFO");
        System.out.println("Email: " + email);
        System.out.println("Username: " + userName);
        System.out.println("Password: " + (password != null ? "****" : "Not set"));
    }
}

public class RegestrationTest {
    public static void main(String[] args) {


        System.out.println("  USER REGISTRATION SYSTEM");

        Registration user1 = new Registration();

        System.out.println("Test 1: Setting Email");
        user1.setEmail("sam@gmail.com");
        user1.setEmail("sara@yahoo.com");

        System.out.println("\nTest 2: Setting Username");
        user1.setUserName("");
        user1.setUserName("sam");
        user1.setUserName("sam123");

        System.out.println("Test 3: Setting Password");
        user1.setPassword("");
        user1.setPassword("pass");
        user1.setPassword("sam123");
        user1.setPassword("mySecure789");

        user1.displayInfo();

        System.out.println();
        System.out.println("  REGISTRATION TEST COMPLETE!");
        System.out.println();
    }
}

