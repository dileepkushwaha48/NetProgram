import java.net.URL;
import java.net.URLConnection;
import java.util.Date;

public class URLConnectionExample {
    public static void main(String[] args) {
        try {
            // Create a URL object for the desired web resource
            URL url = new URL("https://www.example.com");
            
            // Open a connection to the URL
            URLConnection connection = url.openConnection();
            
            // Connect to the server
            connection.connect();
            
            // Get and display the content type
            String contentType = connection.getContentType();
            System.out.println("Content Type: " + contentType);
            
            // Get and display the content length
            int contentLength = connection.getContentLength();
            System.out.println("Content Length: " + (contentLength != -1 ? contentLength + " bytes" : "Unknown"));
            
            // Get and display the date of the resource
            long date = connection.getDate();
            System.out.println("Date: " + (date != 0 ? new Date(date) : "Unknown"));
            
            // Get and display the expiration date of the resource
            long expiration = connection.getExpiration();
            System.out.println("Expiration Date: " + (expiration != 0 ? new Date(expiration) : "Unknown"));
            
            // Get and display the last modified date of the resource
            long lastModified = connection.getLastModified();
            System.out.println("Last Modified: " + (lastModified != 0 ? new Date(lastModified) : "Unknown"));
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
