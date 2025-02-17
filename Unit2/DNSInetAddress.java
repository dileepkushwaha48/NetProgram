
import java.net.*;

public class DNSInetAddress {
    public static void main(String[] args) {
        try {
            InetAddress dnsAddress = InetAddress.getByName("8.8.8.8"); // Google's DNS
            System.out.println("DNS InetAddress: " + dnsAddress);
        } catch (UnknownHostException e) {
            System.out.println("DNS not found: " + e.getMessage());
        }
    }
}
