import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.SocketAddress;

public class DelayedSocketConnection {

    public static void main(String[] args) {
        // create a socket without connecting immeditely.
        Socket socket = new Socket();

        SocketAddress address = new InetSocketAddress("time.nist.gov",13);

        try {
            // connect to the time server with a 5 second timeout.

            System.out.println("Connecting to the time server...");
            socket.connect(address, 5000);
            System.out.println("Connected");

            // set up input stream to read server response.
            BufferedReader reader = new BufferedReader(new InputStreamReader(socket.getInputStream()));

            // read and display the time from the server.
            String serverTime;
            while((serverTime = reader.readLine()) != null){
                System.out.println("Server Time: " + serverTime);
            }

            // close resources.
            reader.close();
            socket.close();
        } catch (IOException e) {
            System.err.println("Connection failed: " + e.getMessage());
        }
    }
    
}
