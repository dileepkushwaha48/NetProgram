import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.SocketException;
import java.net.URISyntaxException;
import java.net.URI;
import java.net.URL;
import java.net.URLConnection;

public class TimeoutExample {
    public static void main(String[] args) {
        try {
            URI uri = new URI("https://www.example.com/");
            URL url = uri.toURL();
            URLConnection connection = url.openConnection();

            // Set timeouts (5 seconds for connection, 3 seconds for reading)
            connection.setConnectTimeout(5000);  // 5000ms = 5 seconds
            connection.setReadTimeout(3000);     // 3000ms = 3 seconds

            System.out.println("Connection Timeout: " + connection.getConnectTimeout() + "ms");
            System.out.println("Read Timeout: " + connection.getReadTimeout() + "ms");

            // Open the connection and read data
            BufferedReader reader = new BufferedReader(new InputStreamReader(connection.getInputStream()));
            System.out.println("Response: " + reader.readLine());
            reader.close();

        } catch (URISyntaxException e) {
            System.err.println("Invalid URI: " + e.getMessage());
        } catch (SocketException e) {
            System.out.println("Request timed out!");
        } catch (IOException e) {
            System.err.println("I/O Error: " + e.getMessage());
        }
    }
}
