import java.io.*;
import java.net.*;

public class SocketWriter {
    public static void main(String[] args) {
        try {
            Socket socket = new Socket("localhost", 8080); // Connect to server
            PrintWriter writer = new PrintWriter(socket.getOutputStream(), true);
            writer.println("Hello, Server!"); // Write message to server
            socket.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
