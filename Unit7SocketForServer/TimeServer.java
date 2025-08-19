import java.io.IOException;
import java.io.OutputStream;
import java.net.ServerSocket;
import java.net.Socket;

public class TimeServer {
    public static final int PORT = 37;

    public static void main(String[] args) {
        long EPOCH_DIFFERENCE = 2208988800L; // Convert from 1970 to 1900 // long literal.

        try (ServerSocket server = new ServerSocket(PORT)) {
            System.out.println("Time Server running on port " + PORT);
            while (true) {
                try (Socket connection = server.accept(); OutputStream out = connection.getOutputStream()) {
                    long secondsSince1900 = (System.currentTimeMillis() / 1000) + EPOCH_DIFFERENCE;

                    // CONVERTING LONG TO 4 BYTE BIG-ENDIAN ARRAY
                    byte[] time = new byte[4];
                    time[0] = (byte) (secondsSince1900 >> 24);
                    time[1] = (byte) (secondsSince1900 >> 16);
                    time[2] = (byte) (secondsSince1900 >> 8);
                    time[3] = (byte) (secondsSince1900);
                    out.write(time);
                    out.flush();

                    System.out.println("Sent time to client: " + secondsSince1900);
                } catch (IOException ex) {
                    System.err.println("Connection Error: " + ex.getMessage());
                }
            }
        } catch (IOException ex) {
            System.err.println("Server Error: " + ex.getMessage());
        }
    }
}
