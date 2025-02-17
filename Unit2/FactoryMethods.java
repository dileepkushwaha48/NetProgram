import java.net.*;

public class FactoryMethods {
    public static void main(String[] args) {
        try {
            InetAddress ip = InetAddress.getByName("google.com");
            System.out.println("getByName(): " + ip);
            System.out.println("getLocalHost(): " + InetAddress.getLocalHost());
            System.out.println("getHostName(): " + ip.getHostName());
            System.out.println("getAddress(): " + ip.getAddress());
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
