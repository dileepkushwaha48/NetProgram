import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.util.Date;

public class UDPServer {
    private final static int PORT = 12345;

    public static void main(String[] args) {
        try (DatagramSocket socket = new DatagramSocket(PORT)) {
            System.out.println("UDP Daytime server is running on port " + PORT);

            while (true) {
                DatagramPacket request = new DatagramPacket(new byte[1024], 1024);
                socket.receive(request); // waits for client's request

                // Prepare the current date and time as a response
                String daytime = new Date().toString();
                byte[] data = daytime.getBytes("US-ASCII"); // Fixed encoding name

                // Send the response back to the client
                InetAddress clientAddress = request.getAddress();
                int clientPort = request.getPort(); // Fixed method name (was getPORT)

                DatagramPacket response = new DatagramPacket(data, data.length, clientAddress, clientPort);
                socket.send(response);
                System.out.println("Responded to " + clientAddress + " at port " + clientPort);
            }

        } catch (IOException e) {
            System.err.println("Could not start or handle server: " + e.getMessage());
        }
    }
}
