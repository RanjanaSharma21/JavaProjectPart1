package ZooEchoSystem.com.zoo.models;

public class Registration {

    private String email;
    private String username;
    private String password;

    public boolean setEmail(String useremail) {

        if ((useremail != null) && (!useremail.isEmpty()) && (useremail.toLowerCase().endsWith("@yahoo.com"))) {
            email = useremail;
            System.out.println("Email accepted!");
            return true;
        }
        else {
            email = "";
            System.out.println("Either email is null or empty or not ending with @yahoo.com");
            return false;
        }
    }

    public boolean setUsername(String username) {
        if ((username != null) && (!username.isEmpty()) && (username.length() > 6)) {
            this.username = username;
            System.out.println("Username accepted!");
            return true;
        }
        else {
            this.username = "";
            System.out.println("Either Username is null or empty or less than 6 characters");
            return false;
        }
    }

    public boolean setPpassword(String password) {
        if ((password != null) && (!password.isEmpty()) && (password.length() > 6) && (!password.contains(this.username))) {
            this.password = password;
            System.out.println("Password accepted!");
            return true;
        }
        else {
            this.password = "";
            System.out.println("Either Password is null or empty or less than 6 characters or contains username");
            return false;
        }
    }
}
