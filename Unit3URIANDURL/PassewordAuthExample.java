import java.net.PasswordAuthentication;

public class PassewordAuthExample {
    public static void main(String[] args) {
        PasswordAuthentication auth = new PasswordAuthentication("admin","secret123".toCharArray());

        System.out.println("Username: " + auth.getUserName());
        System.out.println("Password: " + new String(auth.getPassword())); // Converting char[] to string.
    }
    
}
