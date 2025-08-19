import java.net.InetSocketAddress;
import java.net.Socket;

public class ConnectionDetailsExample {
    public static void main(String[] args) {
        // Connect to a server (e.g., Google)
        try {
            // Create a socket and connect to the server
            Socket socket = new Socket("www.google.com", 80);

            // Retrieve the remote and local socket addresses
            InetSocketAddress remoteAddress = (InetSocketAddress) socket.getRemoteSocketAddress();  // Google address
            InetSocketAddress localAddress = (InetSocketAddress) socket.getLocalSocketAddress();    // Local machine address

            // Print the addresses
            System.out.println("Remote (Server) Address: " + remoteAddress);
            System.out.println("Local (Client) Address: " + localAddress);

            // Close the socket
            socket.close();

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
