import java.net.URL;
import java.net.URLConnection;
import java.util.Map;

public class HeaderFieldExample {
    public static void main(String[] args) {
        try {
            // Create a URL object for the desired web resource
            URL url = new URL("https://www.example.com");
            
            // Open a connection to the URL
            URLConnection connection = url.openConnection();
            
            // Connect to the server
            connection.connect();
            
            // Retrieve and print all header fields
            System.out.println("Header Fields:");
            for (Map.Entry<String, java.util.List<String>> entry : connection.getHeaderFields().entrySet()) {
                String key = entry.getKey();
                java.util.List<String> values = entry.getValue();
                
                // Print key-value pairs
                System.out.println((key != null ? key : "Status") + ": " + String.join(", ", values));
            }
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
