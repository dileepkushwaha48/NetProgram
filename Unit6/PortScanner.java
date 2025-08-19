import java.io.*;
import java.net.*;

public class PortScanner {
    public static void main(String[] args) {
        String host = "localhost";
        for (int port = 1; port <= 1024; port++) {
            try (Socket socket = new Socket()) {
                socket.connect(new InetSocketAddress(host, port), 100); // Timeout of 100ms
                System.out.println("Port " + port + " is open.");
            } catch (IOException e) {
                // Port is closed, do nothing
            }
        }
    }
}
